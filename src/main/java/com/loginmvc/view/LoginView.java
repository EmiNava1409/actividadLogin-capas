
package com.loginmvc.view;

import com.loginmvc.controller.UsuarioController;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    UsuarioController usuarioController =
            new UsuarioController();

    JTextField txtUsuario;
    JTextField txtCorreo;
    JPasswordField txtPassword;

    public LoginView() {

        setTitle("Sistema MVC Login");
        setSize(420, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(
                new Color(220, 190, 255)
        );

        JLabel titulo =
                new JLabel("User Login");

        titulo.setBounds(120, 40, 200, 40);

        titulo.setFont(
                new Font("Arial", Font.PLAIN, 30)
        );

        titulo.setForeground(Color.WHITE);

        JLabel lblUsuario =
                new JLabel("Usuario");

        lblUsuario.setBounds(50, 120, 100, 20);

        txtUsuario =
                new JTextField();

        txtUsuario.setBounds(50, 145, 300, 30);

        JLabel lblCorreo =
                new JLabel("Correo");

        lblCorreo.setBounds(50, 190, 100, 20);

        txtCorreo =
                new JTextField();

        txtCorreo.setBounds(50, 215, 300, 30);

        JLabel lblPassword =
                new JLabel("Password");

        lblPassword.setBounds(50, 260, 100, 20);

        txtPassword =
                new JPasswordField();

        txtPassword.setBounds(50, 285, 300, 30);

        JButton btnRegistrar =
                new JButton("REGISTRAR");

        btnRegistrar.setBounds(50, 360, 140, 40);

        JButton btnLogin =
                new JButton("LOGIN");

        btnLogin.setBounds(210, 360, 140, 40);

        panel.add(titulo);

        panel.add(lblUsuario);
        panel.add(txtUsuario);

        panel.add(lblCorreo);
        panel.add(txtCorreo);

        panel.add(lblPassword);
        panel.add(txtPassword);

        panel.add(btnRegistrar);
        panel.add(btnLogin);

        add(panel);

        btnRegistrar.addActionListener(e -> {

            String mensaje =
                    usuarioController.registrar(
                            txtUsuario.getText(),
                            txtCorreo.getText(),
                            new String(
                                    txtPassword.getPassword()
                            )
                    );

            JOptionPane.showMessageDialog(
                    null,
                    mensaje
            );

            limpiarCampos();
        });

        btnLogin.addActionListener(e -> {

            String mensaje =
                    usuarioController.login(
                            txtUsuario.getText(),
                            new String(
                                    txtPassword.getPassword()
                            )
                    );

            JOptionPane.showMessageDialog(
                    null,
                    mensaje
            );

            limpiarCampos();
        });

        setVisible(true);
    }

    public void limpiarCampos() {

        txtUsuario.setText("");
        txtCorreo.setText("");
        txtPassword.setText("");
    }
}
