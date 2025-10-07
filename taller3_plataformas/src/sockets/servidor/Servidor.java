package sockets.servidor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import sockets.conexion.Conexion;

public class Servidor extends Conexion {

    public Servidor() throws IOException {
        super("servidor");
    }

    public void startServer() {
        try {
            System.out.println("Esperando...");
            cs = ss.accept(); // espera conexión del cliente
            System.out.println("Cliente en linea");

            PrintWriter salidaCliente = new PrintWriter(cs.getOutputStream(), true);
            salidaCliente.println("Petición recibida y aceptada");

            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(cs.getInputStream())
            );

            while ((mensajeServidor = entrada.readLine()) != null) {
                System.out.println("Cliente dice: " + mensajeServidor);
            }

            System.out.println("Fin de la conexion");
            cs.close();
            ss.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

