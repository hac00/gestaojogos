package br.csi.gestaojogos.service;

import br.csi.gestaojogos.model.DadosUsuario;
import br.csi.gestaojogos.model.Usuario;
import br.csi.gestaojogos.model.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    public void salvar(Usuario usuario) {
        // Criptografa a senha do usuário ANTES de salvar
        usuario.setSenha(new BCryptPasswordEncoder().encode(usuario.getSenha()));
        this.repository.save(usuario);
    }

    public List<DadosUsuario> listar() {
        return this.repository.findAll().stream().map(DadosUsuario::new).toList();
    }

    public DadosUsuario getUsuario(Long id) {
        return this.repository.findById(id).map(DadosUsuario::new).orElseThrow();
    }

    public DadosUsuario getUsuarioUUID(UUID uuid){
        return this.repository.findByUuid(uuid).map(DadosUsuario::new).orElseThrow();
    }

    public void excluir(Long id) {
        this.repository.deleteById(id);
    }

    @Transactional
    public void deletarUUID(UUID uuid){
        this.repository.deleteByUuid(uuid);
    }

    public void atualizar(Usuario usuario) {
        Usuario u = this.repository.findById(usuario.getId()).orElseThrow();
        u.setNome(usuario.getNome());
        u.setEmail(usuario.getEmail());
        u.setSenha(new BCryptPasswordEncoder().encode(usuario.getSenha()));
        if (usuario.getPermissao() != null) { u.setPermissao(usuario.getPermissao()); }
        this.repository.save(u);
    }

    public void atualizarUUID(Usuario usuario){
        Usuario u = this.repository.findByUuid(usuario.getUuid()).orElse(null);
        if (u != null){
            u.setNome(usuario.getNome());
            u.setEmail(usuario.getEmail());
            u.setSenha(new BCryptPasswordEncoder().encode(usuario.getSenha()));
            if (usuario.getPermissao() != null) { u.setPermissao(usuario.getPermissao()); }
            this.repository.save(u);
        }
    }
}
