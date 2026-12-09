package br.csi.gestaojogos.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface JogoRepository extends JpaRepository<Jogo, Long>{
    Optional<Jogo> findByUuid(UUID uuid);
    void deleteByUuid(UUID uuid);

    @Query(value = """
        SELECT u.nome AS nome,
               COUNT(j.id) AS totalJogos,
               ROUND(CAST(COALESCE(SUM(j.horas), 0) AS numeric), 1) AS totalHoras
        FROM usuarios u
        LEFT JOIN jogos j ON j.usuario_id = u.id
        WHERE u.id = :usuarioId
        GROUP BY u.nome
        """, nativeQuery = true)
    ResumoUsuario resumoPorUsuario(@Param("usuarioId") Long usuarioId);
}
