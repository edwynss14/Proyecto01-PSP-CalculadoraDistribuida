import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args){

        try (ServerSocket servidor = new ServerSocket(6666)){
            System.out.println("Esperando conexión...");
            try(Socket cliente = servidor.accept();
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {
                System.out.println("Conectado desde: " + cliente.getInetAddress());
                String linea;
                while ((linea = entrada.readLine()) != null) {
                    if (linea.trim().equalsIgnoreCase("ADIOS")) {
                        salida.println("OK Hasta luego");
                        break;
                    } else {
                        salida.println("ECO: " + linea);
                    }

                }
            } catch (IOException e) {
                System.err.println("ERROR: " + e.getMessage());
                System.out.println("Cliente desconectado");
            }
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}
