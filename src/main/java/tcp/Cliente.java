package tcp;

import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {

        String Host = "localhost";
        int Puerto = 8000;

        // CREACIÓN DEL SOCKET
        System.out.println("Cliente iniciado. Descargando archivo...");

        try (Socket cliente = new Socket(Host, Puerto)) {

            // CREO FLUJO DE ENTRADA DESDE EL SERVIDOR
            try (InputStream entrada = cliente.getInputStream();
                 // CREO FLUJO DE SALIDA DEL ARCHIVO
                 FileOutputStream archivo = new FileOutputStream("documento_recibido.pdf"))
            {

                // BUCLE DE RECEPCIÓN DEL ARCHIVO
                byte[] buffer = new byte[4096];
                int bytesLeidos;
                long totalBytes = 0;

                // Mientras se lean bytes, se escriben
                while ((bytesLeidos = entrada.read(buffer)) != -1) {

                    archivo.write(buffer, 0, bytesLeidos);
                    // Actualizo el total de bytes leídos
                    totalBytes += bytesLeidos;
                }

                System.out.println("Bytes recibidos: " + totalBytes);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }// main
}// fin
