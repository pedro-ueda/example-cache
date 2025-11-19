package com.example.example_cache_b;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jogos")
public class JogoController {
    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarJogoPorId(@PathVariable Integer id) {
        long inicio = System.currentTimeMillis();
        Jogo jogo = service.buscarPorId(id);
        long fim = System.currentTimeMillis();

        System.out.println("Demorou: " + (fim - inicio) + " ms");
        return ResponseEntity.ok(jogo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerJogoPorId(@PathVariable Integer id) {
        service.removerJogoPorId(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Jogo> criarJogo(@RequestBody Jogo jogo) {
        Jogo novoJogo = service.criarJogo(jogo);

        return ResponseEntity.status(201).body(novoJogo);
    }
}
