package br.csi.gestaojogos.controller;


import br.csi.gestaojogos.model.DadosUsuario;
import br.csi.gestaojogos.model.Usuario;
import br.csi.gestaojogos.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
@Tag(name = "Usuários", description = "Endpoints para gerenciamento de usuários do sistema")
public class UsuarioController {

    private final UsuarioService service;

    @GetMapping("/listar")
    @Operation(summary = "Listar usuários", description = "Retorna a lista de todos os usuários cadastrados")
    public List<DadosUsuario> listar() {
        return this.service.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuário por ID", description = "Retorna um único usuário correspondente ao ID numérico")
    public DadosUsuario usuario(@PathVariable Long id) {
        return this.service.getUsuario(id);
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar usuário por UUID", description = "Retorna um único usuário correspondente ao UUID fornecido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuário encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = DadosUsuario.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado", content = @Content)
    })
    public DadosUsuario usuarioUuid(@PathVariable UUID uuid) {
        return this.service.getUsuarioUUID(uuid);
    }

    @PostMapping
    @Operation(summary = "Criar um novo usuário", description = "Cadastra um novo usuário no sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Usuario.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    public void salvar(@RequestBody Usuario usuario) {
        this.service.salvar(usuario);
    }

    @PutMapping
    @Operation(summary = "Atualizar usuário por ID", description = "Atualiza os dados de um usuário buscando pelo ID numérico")

    public void atualizar(@RequestBody Usuario usuario) {
        this.service.atualizar(usuario);
    }

    @PutMapping("/uuid")
    @Operation(summary = "Atualizar usuário por UUID", description = "Atualiza os dados de um usuário existente buscando pelo UUID")
    public void atualizarUUID(@RequestBody Usuario usuario) {
        this.service.atualizarUUID(usuario);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar usuário por ID", description = "Remove o usuário pelo ID numérico")
    public void deletar(@PathVariable Long id) {
        this.service.excluir(id);
    }

    @DeleteMapping("/uuid/{uuid}")
    @Operation(summary = "Deletar usuário por UUID", description = "Remove o usuário pelo UUID")
    public void deletarUUID(@PathVariable UUID uuid) {
        this.service.deletarUUID(uuid);
    }
}
