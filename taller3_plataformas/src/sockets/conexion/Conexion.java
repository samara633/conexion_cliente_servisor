package sockets.conexion;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Conexion {
    protected final int PUERTO = 1234;
    protected final String HOST = "localhost";
    protected String mensajeServidor;
    protected ServerSocket ss;
    protected Socket cs;

    public Conexion(String tipo) throws IOException {
        if (tipo.equalsIgnoreCase("servidor")) {
            ss = new ServerSocket(PUERTO);
        } else {
            cs = new Socket(HOST, PUERTO);
        }
    }
}