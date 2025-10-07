package sockets.cliente;

import java.io.IOException;
import java.io.PrintWriter;
import sockets.conexion.Conexion;

public class Cliente extends Conexion {
    
    public Cliente() throws IOException {
        super("cliente");
    }

    public void startClient() {
        try {
            PrintWriter salidaServidor = new PrintWriter(cs.getOutputStream(), true);
            for (int i = 0; i < 2; i++) {
                salidaServidor.println("Este es el mensaje numero " + (i + 1));
            }
            cs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


