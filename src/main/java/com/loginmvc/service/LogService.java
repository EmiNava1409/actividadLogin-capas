
package com.loginmvc.service;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogService {

    public static void guardarLog(
            String tipo,
            String usuario,
            String resultado
    ) {

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd HH:mm:ss"
                );

        String fecha =
                LocalDateTime.now().format(formato);

        String log =
                fecha + " | " +
                tipo + " | " +
                usuario + " | " +
                resultado;

        try {

            FileWriter writer =
                    new FileWriter("logs.txt", true);

            writer.write(log + "\n");

            writer.close();

        } catch (IOException e) {

            System.out.println("Error al guardar log");
        }
    }
}
