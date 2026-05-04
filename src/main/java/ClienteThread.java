import java.io.*;
import java.net.*;

public class ClienteThread extends Thread {
    private Socket socket;

    public ClienteThread(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Preparar Mensaje hacia el cliente true = auto-flush
            PrintWriter flujoSalida = new PrintWriter(socket.getOutputStream(), true);
            flujoSalida.println("Hola Cliente..."); // imprime en consola de cliente a través del socket

            // Obtener mensaje que entra al servidor a través de socket
            BufferedReader flujoEntrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            String clientInput;
            while ((clientInput = flujoEntrada.readLine()) != null) {
                System.out.println("Mensaje recibido de " + socket.getInetAddress().getHostAddress() + ": " + clientInput);
                
                if (clientInput.equalsIgnoreCase("cerrar")) {
                    flujoSalida.println("Adiós...");
                    break;
                }
                
                // Eco o respuesta para que el cliente sepa que sigue conectado
                flujoSalida.println("Servidor recibió: " + clientInput);
            }

            // Cerrar flujos y el socket de este cliente
            flujoEntrada.close();
            flujoSalida.close();
            socket.close();
            System.out.println("Cliente desconectado.");
        } catch (IOException e) {
            System.out.println("Error en el hilo del cliente: " + e.getMessage());
        }
    }
}
