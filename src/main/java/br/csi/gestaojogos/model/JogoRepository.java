package br.csi.gestaojogos.model;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JogoRepository extends JpaRepository<Jogo, Long>{
    Optional<Jogo> findByUuid(UUID uuid);
    void deleteByUuid(UUID uuid);
}
