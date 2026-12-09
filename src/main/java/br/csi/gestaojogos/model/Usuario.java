package br.csi.gestaojogos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.*;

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
    @NotBlank
    private String nome;

    @NonNull
    @Schema(description = "E-mail do usuário", example = "joao@email.com")
    @NotBlank @Email
    private String email;

    @NonNull
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Schema(description = "Senha do usuário", example = "123456")
    @NotBlank @Size(min = 4)
    private String senha;

    @Schema(description = "Permissão do usuário", example = "ROLE_USER")
    @Pattern(regexp = "ROLE_ADMIN|ROLE_USER")
    private String permissao;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Jogo> jogos;
}