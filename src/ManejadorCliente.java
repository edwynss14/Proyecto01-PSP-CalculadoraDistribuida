import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;


public class ManejadorCliente implements Runnable{
    private Socket cliente;
    private double ans = 0.0;
    private ArrayList <String> nombres = new ArrayList<>();
    private ArrayList <Double>  valores = new ArrayList<>();

    public ManejadorCliente(Socket cliente){
        this.cliente = cliente;
    }
    @Override
    public void run() {
        try (Socket s = cliente;
             BufferedReader br = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter pr = new PrintWriter(cliente.getOutputStream(), true);){
            String linea;
            while((linea = br.readLine()) != null){
                if(linea.trim().equalsIgnoreCase("ADIOS")){
                    pr.println("OK Hasta luego");
                    break;
                }else{
                    String respuesta = procesarComando(linea);
                    pr.println(respuesta);
                }
            }
        }catch (IOException e){
            System.out.println("Cliente desconectado: " + e.getMessage());
        }
        Servidor.clienteDesconectado();
    }

    //crear el mismo método (sin static) "procesar comando" porque si utilizo el del servidor , todos los clientes compartirían la misma variable ans e historial
    public String procesarComando(String linea){
        if(linea.trim().isEmpty()){
            return "ERR comando vacío";
        }
        String[] partes = linea.trim().split("\\s+");
        String comando = partes[0].toUpperCase();
        if(comando.equalsIgnoreCase("HISTORIAL")) {
            if (partes.length != 1) {
                return "ERR Número de argumentos inválidos";
            } else {
                return Servidor.obtenerHistorial();
            }
        }
            if(comando.equalsIgnoreCase("GUARDAR")){
                if(partes.length != 3){
                    return "ERR Número de argumentos inválidos";
                }
                double valor;
                if(partes[2].equalsIgnoreCase("ANS")){
                    valor = ans;
                } else {
                    try {
                        valor = Double.parseDouble(partes[2]);
                    } catch (NumberFormatException e) {
                        return "ERR El valor debe ser un número válido";
                    }
                }
                    boolean encontrada = false;
                    for(int i = 0; i < nombres.size(); i++){
                        if(nombres.get(i).equalsIgnoreCase(partes[1])){
                            valores.set(i, valor);
                            encontrada = true;
                        }
                    }
                    if(!encontrada){
                        nombres.add(partes[1]);
                        valores.add(valor);
                    }
                    return "OK " + partes[1] + " = " + valor;
                }


        if(!comando.equalsIgnoreCase("SUMA") && !comando.equalsIgnoreCase("RESTA") && !comando.equalsIgnoreCase("MULTIPLICA") && !comando.equalsIgnoreCase("DIVIDE") && !comando.equalsIgnoreCase("RAIZ") && !comando.equalsIgnoreCase("POT") && !comando.equalsIgnoreCase("PORC") && !comando.equalsIgnoreCase("MEDIA") && !comando.equalsIgnoreCase("MAX")){
            return "ERR Comando desconocido";
        }
        double[] nums = new double[partes.length - 1];
        double resultado = 0.0;

        try{
            for(int i = 1; i < partes.length; i++){
                if(partes[i].equalsIgnoreCase("ANS")){
                    nums[i-1] = ans;
                }else{
                    int pos = nombres.indexOf(partes[i]);
                    if (pos != -1){
                        nums[i-1] = valores.get(pos);
                    } else {
                        nums[i-1] = Double.parseDouble(partes[i]);
                    }
                }
            }


        }catch (NumberFormatException e){
            return "ERR Los operandos deben ser números válidos";
        }
        switch(comando){
            case "SUMA":
                if(partes.length < 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = nums[0];
                for(int i = 1; i < nums.length; i++){
                    resultado += nums[i];
                }
                break;
            case "RESTA":
                if(partes.length < 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = nums[0];
                for(int i = 1; i < nums.length; i++){
                    resultado -= nums[i];
                }
                break;
            case "MULTIPLICA":
                if(partes.length < 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = nums[0];
                for(int i = 1; i < nums.length; i++){
                    resultado *= nums[i];
                }
                break;
            case "DIVIDE":
                if(partes.length < 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = nums[0];
                for(int i = 1; i < nums.length; i++){
                    if(nums[i] == 0){
                        return "ERR División por cero no está permitido";
                    }else{
                        resultado /= nums[i];
                    }
                }
                break;
            case "RAIZ":
                if(partes.length != 2){
                    return "ERR Número de argumentos inválidos";
                }else if(nums[0] < 0){
                    return "ERR No se puede calcular la raíz de un número negativo";
                }else{
                    resultado = Math.sqrt(nums[0]);
                }

                break;

            case "POT":
                if(partes.length != 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = Math.pow(nums[0], nums[1]);
                break;

            case "PORC":
                if(partes.length != 3){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = (nums[0]*nums[1])/100;
                break;

            case "MEDIA":
                if(partes.length < 3){
                    return "ERR Número de argumentos inválidos";
                }
                double suma = 0;
                for(int i = 0; i < partes.length - 1; i++){
                    suma += nums[i];
                }
                resultado = suma/nums.length;
                break;

            case "MAX":
                if(partes.length < 3 ){
                    return "ERR Número de argumentos inválidos";
                }
                resultado = nums[0];
                for(int i = 1; i < nums.length; i++){
                    if(nums[i] > resultado){
                        resultado = nums[i];
                    }
                }
                break;

        }
        ans = resultado;
        String operandos = "";
        for(int i = 0; i < nums.length; i++){
            operandos += nums[i] + " ";
        }
        Servidor.agregarHistorial("[" + cliente.getInetAddress().getHostAddress() + ":" + cliente.getPort() + "] " + comando + " " + operandos + "= " + resultado);
        return "OK " + resultado;
    }
}
