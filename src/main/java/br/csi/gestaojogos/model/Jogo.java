package br.csi.gestaojogos.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "jogos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Jogo {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @UuidGenerator
    private UUID uuid;
    @NonNull
    private String nome;
    @NonNull
    private String genero;
    @NonNull
    private String plataforma;
    private double horas;
    private int nota;
    private boolean jogando;
    private String capa;
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @NonNull
    private Usuario usuario;

}
