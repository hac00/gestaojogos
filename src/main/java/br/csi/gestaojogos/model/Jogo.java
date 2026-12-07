package br.csi.gestaojogos.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

import jakarta.validation.constraints.*;

@Entity
@Table(name = "jogos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Jogo {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único (Chave Primária)", example = "1", hidden = true)
    private Long id;
    @UuidGenerator
    @Schema(description = "UUID do jogo para identificação pública", example = "a9087141-5196-4158-97f3-38cb6e0d42c1")
    private UUID uuid;
    @NonNull
    @Schema(description = "Nome do jogo", example = "The Last of Us Part I")
    @NotBlank
    private String nome;
    @NonNull
    @Schema(description = "Gênero do jogo", example = "Ação/Aventura")
    @NotBlank
    private String genero;
    @NonNull
    @Schema(description = "Plataforma onde o jogo é jogado", example = "PS5")
    @NotBlank
    private String plataforma;
    @Schema(description = "Horas jogadas", example = "30.5")
    @PositiveOrZero
    private double horas;
    @Schema(description = "Nota atribuída ao jogo (0 a 10)", example = "10")
    @Min(0) @Max(10)
    private int nota;
    @Schema(description = "Indica se o usuário está jogando no momento", example = "false")
    private boolean jogando;
    @Schema(description = "URL da imagem de capa do jogo", example = "https://images.igdb.com/igdb/image/upload/t_cover_big/coa1gq.webp")
    private String capa;
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @NonNull
    @Schema(description = "Usuário proprietário jogo")
    @NotNull
    private Usuario usuario;

}
