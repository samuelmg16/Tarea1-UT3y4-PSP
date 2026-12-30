package tcp;

import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] arg) {

        // CREACIÓN DEL SOCKET SERVIDOR
        int numeroPuerto = 8000;
        System.out.println("Servidor iniciado. Esperando al cliente...");
        // try with resources, para cerrar automáticamente el socket al finalizar
        try (ServerSocket servidor = new ServerSocket(numeroPuerto)) {
            // Aceptamos la conexión del cliente
            Socket clienteConectado = servidor.accept();

            // CREO FLUJO DE ENTRADA DEL ARCHIVO
            try (FileInputStream archivo = new FileInputStream("documento.pdf");
                 // CREO FLUJO DE SALIDA AL CLIENTE
                 OutputStream salida = clienteConectado.getOutputStream())
            {

                // BUCLE DE ENVÍO DEL ARCHIVO
                // 4096 en vez de 1024 como en los apuntes para enviar más rápido archivos grandes
                byte[] buffer = new byte[4096];
                int bytesLeidos;
                long totalBytes = 0;

                // Mientras se lean bytes, se escriben (se envían al cliente)
                while ((bytesLeidos = archivo.read(buffer)) != -1) {

                    salida.write(buffer, 0, bytesLeidos);
                    // Actualizo el total de bytes leídos
                    totalBytes += bytesLeidos;
                }
                // Flush para asegurarnos de que se envíen todos los datos
                salida.flush();

                System.out.println("Bytes enviados: " + totalBytes);

            }

            // Se han terminado de enviar datos
            // Cierro el flujo de salida para indicar al cliente que no hay más datos
            clienteConectado.close();
            System.out.println("Transferencia finalizada.");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }// main
}// fin
