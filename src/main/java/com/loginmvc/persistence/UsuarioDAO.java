
package com.loginmvc.persistence;

import com.loginmvc.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDAO {

    public boolean registrarUsuario(Usuario usuario) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO usuarios(username, correo, password) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getCorreo());
            ps.setString(3, usuario.getPassword());

            ps.executeUpdate();

            conexion.close();

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    public boolean loginUsuario(
            String username,
            String password
    ) {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM usuarios WHERE username = ? AND password = ?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            boolean existe = rs.next();

            conexion.close();

            return existe;

        } catch (Exception e) {

            return false;
        }
    }
}
