import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args){
        try(Socket socket = new Socket("localhost", 6666)){
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pr = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);
            while(true){
                System.out.println("> ");
                String linea = scanner.nextLine();
                if(linea.trim().isEmpty()){
                    continue;
                }
                pr.println(linea);
                String respuesta = br.readLine();
                if(respuesta == null){
                    System.out.println("El servidor ha caído");
                    break;
                }else if(respuesta != null){
                    System.out.println(respuesta);
                }
                if(linea.trim().equalsIgnoreCase("ADIOS")){
                    break;
                }

            }
        }catch (IOException e){
            System.out.println("No se pudo conectar con el servidor");
        }
    }
}
