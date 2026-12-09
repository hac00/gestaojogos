package br.csi.gestaojogos.controller;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.model.ResumoUsuario;
import br.csi.gestaojogos.service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jogo")
@RequiredArgsConstructor
@Tag(name = "Jogos", description = "Endpoints para gerenciamento do acervo de jogos")
@SecurityRequirement(name = "bearerAuth")
public class JogoController {

    private final JogoService service;

    @GetMapping("/listar")
    @Operation(summary = "Listar jogos", description = "Retorna a lista de todos os jogos cadastrados")
    public List<Jogo> listar() {
        return this.service.listar();
    }

    @GetMapping("/resumo/{usuarioId}")
    @Operation(summary = "Resumo do usuário", description = "Retorna o total de jogos e de horas jogadas de um usuário")
    public ResumoUsuario resumo(@PathVariable Long usuarioId) {
        return this.service.resumoPorUsuario(usuarioId);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar jogo por ID", description = "Retorna um único jogo correspondente ao ID numérico")
    public Jogo jogo(@PathVariable Long id) {
        return this.service.getJogo(id);
    }

    @GetMapping("/uuid/{uuid}")
    @Operation(summary = "Buscar jogo por UUID", description = "Retorna um único jogo correspondente ao UUID fornecido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Jogo encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Jogo.class))),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado", content = @Content)
    })
    public Jogo jogoUuid(@PathVariable UUID uuid) {
        return this.service.getJogoUUID(uuid);
    }

    @PostMapping
    @Operation(summary = "Criar um novo jogo", description = "Cria um novo registro de jogo no banco de dados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Jogo criado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Jogo.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos", content = @Content)
    })
    @Transactional
    public ResponseEntity<Jogo> salvar(@RequestBody @Valid Jogo jogo, UriComponentsBuilder uriBuilder) {
        this.service.salvar(jogo);
        URI uri = uriBuilder.path("/jogo/{id}").buildAndExpand(jogo.getId()).toUri();
        return ResponseEntity.created(uri).body(jogo);
    }

    @PutMapping
    public ResponseEntity<Jogo> atualizar(@RequestBody @Valid Jogo jogo) {
        this.service.atualizar(jogo);
        return ResponseEntity.ok(this.service.getJogo(jogo.getId()));
    }

    @PutMapping("/uuid")
    @Operation(summary = "Atualizar jogo por ID", description = "Atualiza um jogo buscando pelo ID numérico")
    public ResponseEntity<Jogo> atualizarUUID(@RequestBody @Valid Jogo jogo) {
        this.service.atualizarUUID(jogo);
        return ResponseEntity.ok(this.service.getJogoUUID(jogo.getUuid()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar jogo por ID", description = "Remove o jogo pelo ID numérico")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        this.service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/uuid/{uuid}")
    @Operation(summary = "Deletar jogo por UUID", description = "Remove o jogo pelo UUID")
    public ResponseEntity<Void> deletarUUID(@PathVariable UUID uuid) {
        this.service.deletarUUID(uuid);
        return ResponseEntity.noContent().build();
    }
}