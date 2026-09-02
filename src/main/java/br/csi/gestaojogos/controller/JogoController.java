package br.csi.gestaojogos.controller;

import br.csi.gestaojogos.model.Jogo;
import br.csi.gestaojogos.service.JogoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jogos")
@RequiredArgsConstructor
public class JogoController {

    private final JogoService service;

    @GetMapping
    public List<Jogo> listar() {
        return this.service.listar();
    }

    @PostMapping
    public void salvar(@RequestBody Jogo jogo) {
        this.service.salvar(jogo);
    }
}