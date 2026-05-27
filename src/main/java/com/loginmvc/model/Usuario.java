
package com.loginmvc.model;

public class Usuario {

    private String username;
    private String correo;
    private String password;

    public Usuario(String username, String correo, String password) {
        this.username = username;
        this.correo = correo;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }
}
