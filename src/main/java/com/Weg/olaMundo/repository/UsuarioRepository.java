package com.Weg.olaMundo.repository;

import com.Weg.olaMundo.model.Usuario;
import com.Weg.olaMundo.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsuarioRepository {

    public List<Usuario> listarUsuarios() throws SQLException {
        List<Usuario> listaUsuarios = new ArrayList<>();

        String query = "Select nome, email from usuarios";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Usuario usuario =  new Usuario(nome , email);
                listaUsuarios.add(usuario);
            }
        }
        return listaUsuarios;
    }

    public void inserirUsuario(Usuario usuario) throws SQLException {

        String query = """
            INSERT INTO usuarios (nome, email)
            VALUES (?, ?)
            """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());

            stmt.executeUpdate();
        }
    }

    public void atualizarUsuario(Usuario usuario, int id)throws SQLException{
        String query = """
                UPDATE usuarios 
                set nome = ?,
                email = ?
                where id = ?
                """;

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(query)){
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setInt(3, id);
            stmt.executeUpdate();
        }

    }
}