package com.example.example_cache_b;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Random;

@Service
public class JogoService {
    private final JogoRepository repository;

    public JogoService (JogoRepository repository) {
        this.repository = repository;
    }

    @Cacheable(value = "jogoPorId", key = "#id")
    public Jogo buscarPorId(Integer id) {
        simularLatencia();

        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @CacheEvict(value = "jogoPorId", key = "#id")
    public void removerJogoPorId(Integer id ) {
        if(!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);

        repository.deleteById(id);
    }

    @Cacheable(value = "jogo", key = "#jogo.id")
    public Jogo criarJogo(Jogo jogo) {
        return repository.save(jogo);
    }

    private void simularLatencia() {
        Random random = new Random();
        int atraso = random.nextInt(3, 9);

        try {
            Thread.sleep(atraso * 1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
