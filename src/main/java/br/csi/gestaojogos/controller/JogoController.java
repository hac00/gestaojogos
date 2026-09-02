package br.csi.gestaojogos.controller;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.service.JogoService;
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
@RequestMapping("/jogo")
@RequiredArgsConstructor
@Tag(name = "Jogos", description = "Endpoints para gerenciamento do acervo de jogos")
public class JogoController {

    private final JogoService service;

    @GetMapping("/listar")
    @Operation(summary = "Listar jogos", description = "Retorna a lista de todos os jogos cadastrados")
    public List<Jogo> listar() {
        return this.service.listar();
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
    public void salvar(@RequestBody Jogo jogo) {
        this.service.salvar(jogo);
    }

    @PutMapping
    public void atualizar(@RequestBody Jogo jogo) {
        this.service.atualizar(jogo);
    }

    @PutMapping("/uuid")
    @Operation(summary = "Atualizar jogo por ID", description = "Atualiza um jogo buscando pelo ID numérico")
    public void atualizarUUID(@RequestBody Jogo jogo) {
        this.service.atualizarUUID(jogo);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar jogo por ID", description = "Remove o jogo pelo ID numérico")
    public void deletar(@PathVariable Long id) {
        this.service.excluir(id);
    }

    @DeleteMapping("/uuid/{uuid}")
    @Operation(summary = "Deletar jogo por UUID", description = "Remove o jogo pelo UUID")
    public void deletarUUID(@PathVariable UUID uuid) {
        this.service.deletarUUID(uuid);
    }
}