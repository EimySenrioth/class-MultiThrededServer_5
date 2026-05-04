import java.io.*;
import java.net.*;

public class MultiUserServer_4 {
    public static void main(String[] args) {
        try {
            ServerSocket socketServidor = new ServerSocket(9090);
            System.out.println("Servidor multihilo esperando a clientes en el puerto 9090...");
            
            boolean stop = false;
            
            while (!stop) {
                // Espera a que haya una conexión de un cliente
                Socket socket = socketServidor.accept(); 
                System.out.println("Nuevo cliente conectado: " + socket.getInetAddress().getHostAddress());

                // Crear y arrancar un nuevo hilo para atender al cliente
                ClienteThread hilo = new ClienteThread(socket);
                hilo.start();
            }
            
            socketServidor.close();
            
        } catch (IOException e) {            
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    } 
}
