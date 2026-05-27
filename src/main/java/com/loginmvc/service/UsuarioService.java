
package com.loginmvc.service;

import com.loginmvc.model.Usuario;
import com.loginmvc.persistence.UsuarioDAO;
import com.loginmvc.utils.HashUtil;

public class UsuarioService {

    UsuarioDAO usuarioDAO =
            new UsuarioDAO();

    public String registrar(
            String username,
            String correo,
            String password
    ) {

        if (!correo.contains("@")
                || !correo.contains(".")) {

            LogService.guardarLog(
                    "REGISTRO",
                    username,
                    "Correo inválido"
            );

            return "Correo inválido";
        }

        if (password.length() < 6) {

            LogService.guardarLog(
                    "REGISTRO",
                    username,
                    "Contraseña corta"
            );

            return "Mínimo 6 caracteres";
        }

        String hash =
                HashUtil.generarHash(password);

        Usuario usuario =
                new Usuario(username, correo, hash);

        boolean registrado =
                usuarioDAO.registrarUsuario(usuario);

        if (registrado) {

            LogService.guardarLog(
                    "REGISTRO",
                    username,
                    "Exitoso"
            );

            return "Usuario registrado";
        }

        return "Error al registrar";
    }

    public String login(
            String username,
            String password
    ) {

        String hash =
                HashUtil.generarHash(password);

        boolean acceso =
                usuarioDAO.loginUsuario(
                        username,
                        hash
                );

        if (acceso) {

            LogService.guardarLog(
                    "LOGIN",
                    username,
                    "Acceso exitoso"
            );

            return "Bienvenido " + username;

        } else {

            LogService.guardarLog(
                    "LOGIN",
                    username,
                    "Credenciales incorrectas"
            );

            return "Usuario o contraseña incorrecta";
        }
    }
}
