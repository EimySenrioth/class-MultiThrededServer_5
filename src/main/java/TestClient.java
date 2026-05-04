import java.io.*;
import java.net.*;

public class TestClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9090);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            
            System.out.println("Servidor dice: " + in.readLine());
            out.println("Mensaje de prueba desde el cliente");
            System.out.println("Mensaje enviado al servidor.");
            
        } catch (IOException e) {
            System.err.println("Error conectando al servidor: " + e.getMessage());
        }
    }
}
