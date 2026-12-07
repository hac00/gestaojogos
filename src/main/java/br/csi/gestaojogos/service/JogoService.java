package br.csi.gestaojogos.service;

import br.csi.gestaojogos.model.Estatisticas;
import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.model.JogoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JogoService {

    private final JogoRepository repository;

    public void validarJogo(Jogo j) {
        if (j.getNome() == null || j.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do jogo é obrigatório.");
        }
        if (j.getHoras() < 0) {
            throw new IllegalArgumentException("A quantidade de horas não pode ser negativa.");
        }
        if (j.getNota() < 0 || j.getNota() > 10) {
            throw new IllegalArgumentException("A nota precisa estar estritamente entre 0 e 10.");
        }
    }

    public void salvar(Jogo j) {
        validarJogo(j);
        this.repository.save(j);
    }

    public List<Jogo> listar() {
        return this.repository.findAll();
    }

    public Jogo getJogo(Long id) {
        return this.repository.findById(id).orElseThrow();
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }

    public void atualizar(Jogo jogo) {
        validarJogo(jogo);
        Jogo j = this.repository.findById(jogo.getId()).orElseThrow();
        j.setNome(jogo.getNome());
        j.setGenero(jogo.getGenero());
        j.setPlataforma(jogo.getPlataforma());
        j.setHoras(jogo.getHoras());
        j.setNota(jogo.getNota());
        j.setJogando(jogo.isJogando());
        j.setCapa(jogo.getCapa());
        this.repository.save(j);
    }

    public Estatisticas calcularEstatisticas(List<Jogo> lista) {
        int totalJogos = lista.size();
        double totalHoras = 0.0;
        double somaNotas = 0.0;
        int jogosAvaliados = 0;
        int jogando = 0;
        int backlog = 0;

        for (Jogo jogo : lista) {
            totalHoras += jogo.getHoras();
            if (jogo.getNota() > 0) {
                somaNotas += jogo.getNota();
                jogosAvaliados++;
            }
            if (jogo.isJogando()) {
                jogando++;
            } else {
                backlog++;
            }
        }

        double mediaNotas = jogosAvaliados > 0 ? (somaNotas / jogosAvaliados) : 0.0;
        String mediaFormatada = String.format("%.1f", mediaNotas);

        return new Estatisticas(totalJogos, totalHoras, mediaFormatada, jogando, backlog);
    }

    public Jogo getJogoUUID(UUID uuid) {
        return this.repository.findByUuid(uuid).orElseThrow();
    }

    @Transactional
    public void deletarUUID(UUID uuid) {
        this.repository.deleteByUuid(uuid);
    }

    public void atualizarUUID(Jogo jogo) {
        validarJogo(jogo);
        Jogo j = this.repository.findByUuid(jogo.getUuid()).orElse(null);
        if (j != null) {
            j.setNome(jogo.getNome());
            j.setGenero(jogo.getGenero());
            j.setPlataforma(jogo.getPlataforma());
            j.setHoras(jogo.getHoras());
            j.setNota(jogo.getNota());
            j.setJogando(jogo.isJogando());
            j.setCapa(jogo.getCapa());
            this.repository.save(j);
        }
    }

}