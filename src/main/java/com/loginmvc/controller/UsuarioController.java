
package com.loginmvc.controller;

import com.loginmvc.service.UsuarioService;

public class UsuarioController {

    UsuarioService usuarioService =
            new UsuarioService();

    public String registrar(
            String username,
            String correo,
            String password
    ) {

        return usuarioService.registrar(
                username,
                correo,
                password
        );
    }

    public String login(
            String username,
            String password
    ) {

        return usuarioService.login(
                username,
                password
        );
    }
}
