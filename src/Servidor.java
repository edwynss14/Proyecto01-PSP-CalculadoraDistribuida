import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    private static double ans = 0.0;
    private static ArrayList<String> historial = new ArrayList<>();
    public static void main(String[] args){

        try (ServerSocket servidor = new ServerSocket(6666)){
            System.out.println("Esperando conexión...");
            try(Socket cliente = servidor.accept();
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)) {
                System.out.println("Conectado desde: " + cliente.getInetAddress());
                ans = 0.0;
                String linea;
                while ((linea = entrada.readLine()) != null) {
                    if (linea.trim().equalsIgnoreCase("ADIOS")) {
                        salida.println("OK Hasta luego");
                        break;
                    } else {
                        String respuesta = procesarComando(linea);
                        salida.println(respuesta);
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

    // Este método procesa el comando que recibe en el cliente (Socket) y le devuelve una respuesta por parte del servidor
    public static String procesarComando(String linea){
        if(linea.trim().isEmpty()){
            return "ERR comando vacío";
        }
        String[] partes = linea.trim().split("\\s+");
        String comando = partes[0].toUpperCase();
        if(comando.equalsIgnoreCase("HISTORIAL")){
            if(partes.length != 1){
                return "ERR Número de argumentos inválidos";
            } else if (historial.isEmpty()) {
                return "OK Historial vacío";
            } else if (historial != null) {
                return "OK " + String.join(" | ", historial); // método de java que saca de la lista todos los textos y los une todo en una cadena de texto
            }
        }
        if(!comando.equalsIgnoreCase("SUMA") && !comando.equalsIgnoreCase("RESTA") && !comando.equalsIgnoreCase("MULTIPLICA") && !comando.equalsIgnoreCase("DIVIDE")){
            return "ERR Comando desconocido";
        } else if (partes.length != 3) {
            return "ERR Número de argumentos inválidos";

        }
        double num1;
        double num2;
        double resultado = 0.0;

        try{
            if(partes[1].equalsIgnoreCase("ANS")){
                num1 = ans;
            }else{
                num1 = Double.parseDouble(partes[1]);
            }
            if(partes[2].equalsIgnoreCase("ANS")){
                num2 = ans;
            }else{
                num2 = Double.parseDouble(partes[2]);
            }

        }catch (NumberFormatException e){
            return "ERR Los operandos deben ser números válidos";
        }
        switch(comando){
            case "SUMA":
                resultado = num1 + num2;
                break;
            case "RESTA":
                resultado = num1 - num2;
                break;
            case "MULTIPLICA":
                resultado = num1 * num2;
                break;
            case "DIVIDE":
                if (num2 == 0){
                    return "ERR División por cero no está permitido";
                } else if (num2 != 0) {
                    resultado = num1/num2;
                }
                break;
        }
        ans = resultado;
        historial.add(comando + " " + num1 + " " + num2 + " = " + resultado);
        return "OK " + resultado;
    }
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
