import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Servidor {
    private static ArrayList<String> historial = new ArrayList<>();
    private static final int n_clientes = 5;
    private static AtomicInteger clientesAct = new AtomicInteger(0);
    private Socket cliente;
    public static void main(String[] args){

        try (ServerSocket servidor = new ServerSocket(6666)){
            System.out.println("Esperando conexión...");
            while(true){
                Socket cliente = servidor.accept();
                if(clientesAct.get() >= 5){
                    Socket s = cliente;
                    PrintWriter pr = new PrintWriter(cliente.getOutputStream(), true);
                    pr.println("ERR Servidor lleno");
                    cliente.close();
                }
                System.out.println("Cliente conectado desde: " + cliente.getInetAddress() + ":" + cliente.getPort());
                new Thread(new ManejadorCliente(cliente)).start();
                Executors.newFixedThreadPool(n_clientes);
            }
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    // Este método procesa el comando que recibe en el cliente (Socket) y le devuelve una respuesta por parte del servidor(eliminado)

    public static synchronized void agregarHistorial(String registro){
        if(historial.size() >= 10){
            historial.remove(0);
        }
        historial.add(registro);
    }

    public static synchronized String obtenerHistorial(){
        if(historial.isEmpty()){
            return "OK Historial vacío";
        } else{
            return "OK " + String.join(" | ", historial);


        }
    }
}
