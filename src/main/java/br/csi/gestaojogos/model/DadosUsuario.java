package br.csi.gestaojogos.model;

import java.util.UUID;

public record DadosUsuario(Long id, UUID uuid, String nome, String email, String permissao) {

    public DadosUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getUuid(), usuario.getNome(), usuario.getEmail(), usuario.getPermissao());
    }
}
