package com.Weg.olaMundo.controller;

import com.Weg.olaMundo.model.Usuario;
import com.Weg.olaMundo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;


import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/,")
public class olaMundoController {
    
    private final UsuarioService usuarioService;
    
    public olaMundoController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> olaMundo() throws SQLException {
        List<Usuario> listUsuario = new ArrayList<>();
        
        try {
            listUsuario = usuarioService.listarUsuarios();
            
        }catch (SQLException e){
          e.printStackTrace();  
        }
        
        return listUsuario;
    }

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario) throws SQLException {

        try{
            usuarioService.criarUsuario(usuario);
        }catch (SQLException e){
            e.printStackTrace();
        }

        return usuario;
    }

    @PutMapping("/{id}")
    public Usuario updateUsuario(
        @PathVariable int id,
        @RequestBody Usuario usuario
    ){
        try{
            return usuarioService.atualizarUsuario(usuario, id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }
}
