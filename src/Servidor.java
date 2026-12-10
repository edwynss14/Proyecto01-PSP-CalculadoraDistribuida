import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Servidor {
    private static ArrayList<String> historial = new ArrayList<>();
    private static final int n_clientes = 5;
    private static ExecutorService pool = Executors.newFixedThreadPool(n_clientes);
    private static AtomicInteger clientesAct = new AtomicInteger(0);
    public static void main(String[] args){

        try (ServerSocket servidor = new ServerSocket(6666)){
            System.out.println("Esperando conexión...");
            while(true){
                Socket cliente = servidor.accept();
                if(clientesAct.get() >= 5){
                    PrintWriter pr = new PrintWriter(cliente.getOutputStream(), true);
                    pr.println("ERR Servidor lleno");
                    cliente.close();
                }else{
                    int totalClientes = clientesAct.incrementAndGet();
                    System.out.println("Cliente conectado desde: " + cliente.getInetAddress() + ":" + cliente.getPort());
                    pool.execute(new ManejadorCliente(cliente));
                }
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

    //método, que disminuye el total de clientes cuando uno se salga
    public static void clienteDesconectado(){
        clientesAct.decrementAndGet();
    }
}
