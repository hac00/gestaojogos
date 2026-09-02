package br.csi.gestaojogos.controller;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.service.JogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jogo")
@RequiredArgsConstructor
public class JogoController {

    private final JogoService service;

    @GetMapping("/listar")
    public List<Jogo> listar() {
        return this.service.listar();
    }

    @GetMapping("/{id}")
    public Jogo jogo(@PathVariable Long id) {
        return this.service.getJogo(id);
    }

    @GetMapping("/uuid/{uuid}")
    public Jogo jogoUuid(@PathVariable UUID uuid) {
        return this.service.getJogoUUID(uuid);
    }

    @PostMapping
    public void salvar(@RequestBody Jogo jogo) {
        this.service.salvar(jogo);
    }

    @PutMapping
    public void atualizar(@RequestBody Jogo jogo) {
        this.service.atualizar(jogo);
    }

    @PutMapping("/uuid")
    public void atualizarUUID(@RequestBody Jogo jogo) {
        this.service.atualizarUUID(jogo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        this.service.excluir(id);
    }

    @DeleteMapping("/uuid/{uuid}")
    public void deletarUUID(@PathVariable UUID uuid) {
        this.service.deletarUUID(uuid);
    }
}