package br.csi.gestaojogos.controller;


import br.csi.gestaojogos.model.Usuario;
import br.csi.gestaojogos.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping("/listar")
    public List<Usuario> listar() {
        return this.service.listar();
    }

    @GetMapping("/{id}")
    public Usuario usuario(@PathVariable Long id) {
        return this.service.getUsuario(id);
    }

    @GetMapping("/uuid/{uuid}")
    public Usuario usuarioUuid(@PathVariable UUID uuid) {
        return this.service.getUsuarioUUID(uuid);
    }

    @PostMapping
    public void salvar(@RequestBody Usuario usuario) {
        this.service.salvar(usuario);
    }

    @PutMapping
    public void atualizar(@RequestBody Usuario usuario) {
        this.service.atualizar(usuario);
    }

    @PutMapping("/uuid")
    public void atualizarUUID(@RequestBody Usuario usuario) {
        this.service.atualizarUUID(usuario);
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
