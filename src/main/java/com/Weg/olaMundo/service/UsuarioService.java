package com.Weg.olaMundo.service;

import com.Weg.olaMundo.model.Usuario;
import com.Weg.olaMundo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository){

        this.repository = repository;
    }

    public List<Usuario> listarUsuarios() throws SQLException{
        return repository.listarUsuarios();
    }

    public void criarUsuario(Usuario usuario) throws SQLException {
        repository.inserirUsuario(usuario);
    }

    public Usuario atualizarUsuario(Usuario usuario, int id)throws SQLException{
        usuario.setId(id);
        repository.atualizarUsuario(usuario, id);

        return usuario;
    }

}
