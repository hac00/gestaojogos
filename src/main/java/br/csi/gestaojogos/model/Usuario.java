package br.csi.gestaojogos.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único sequencial", example = "1", hidden = true)
    private Long id;

    @UuidGenerator
    @Schema(description = "UUID do usuário", example = "bb7bc283-2910-42c0-8f29-8f871670508a")
    private UUID uuid;

    @NonNull
    @Schema(description = "Nome completo do usuário", example = "João Silva")
    private String nome;

    @NonNull
    @Schema(description = "E-mail do usuário", example = "joao@email.com")
    private String email;

    @NonNull
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Schema(description = "Senha do usuário", example = "123456")
    private String senha;

    @Schema(description = "Permissão do usuário", example = "ROLE_USER")
    private String permissao;
}