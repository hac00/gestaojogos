package br.csi.gestaojogos.service;

import br.csi.gestaojogos.model.Usuario;
import br.csi.gestaojogos.model.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    public void salvar(Usuario usuario) {
        this.repository.save(usuario);
    }

    public List<Usuario> listar() {
        return this.repository.findAll();
    }

    public Usuario getUsuario(Long id) {
        return this.repository.findById(id).orElse(null);
    }

    public Usuario getUsuarioUUID(UUID uuid){
        return this.repository.findByUuid(uuid).orElse(null);
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }

    @Transactional
    public void deletarUUID(UUID uuid){
        this.repository.deleteByUuid(uuid);
    }

    public void atualizar(Usuario usuario) {
        Usuario u = this.repository.getReferenceById(usuario.getId());
        u.setNome(usuario.getNome());
        u.setEmail(usuario.getEmail());
        u.setSenha(usuario.getSenha());
        this.repository.save(u);
    }

    public void atualizarUUID(Usuario usuario){
        Usuario u = this.repository.findByUuid(usuario.getUuid()).orElse(null);
        if (u != null){
            u.setNome(usuario.getNome());
            u.setEmail(usuario.getEmail());
            u.setSenha(usuario.getSenha());
            this.repository.save(u);
        }
    }
}