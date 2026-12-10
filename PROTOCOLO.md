# PROTOCOLO

## Transporte puerto y codificación

Primero usaré TCP sobre sockets de flujo (ServerSocker, Socket)
Para ello usamos el puerto 6666
Los mensajes se envían sobre texto plano UTF-8

## Quién habla primero y cómo termina la sesión

Para ello primero probamos `nc` que será el cliente que hablará primero
enviando directamente un comando

La sesión se terminará cuando escriba `ADIÓS` y el servidor responderá con el mensaje de
despedida `OK Hasta luego`, para cerrar luego el Socket

## Tabla de comandos

| Comando y formato  | Descripción | Respuesta correcta | Posibles errores |
|:-------------------|:---:|:---:|:---:|
| **SUMA 2 3**       | `2+3` | **5** | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido** |
| **RESTA**          | `7-4` | **3** | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido** |
| **MULTIPLICACION** | `3*3` | **9** | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido** |
| **DIVISION**       | `10/2` | **5** | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido, dividir entre 0** |
| **RAIZ 16**        | `√16` | **4** | **Número negativo, número de argumentos inválidos, comando inválido** |
| **POT 2 3**        | `2^3` | **8** | **Número de argumentos inválidos, operandos no válidos, comando inválido** |
| **PORC 200 10**    | `10% de 200` | **20** | **Número de argumentos inválidos, operandos no válidos, comando inválido** |
| **MEDIA 4 8 6**    | `(4+8+6)/3` | **6** | **Menos de 2 operandos, operandos no válidos, comando inválido** |
| **MAX 2 9 5**      | `Máximo` | **9** | **Menos de 2 operandos, operandos no válidos, comando inválido** |
| **GUARDAR x 5**    | `Guarda variable x = 5` | **OK x = 5.0** | **Número de argumentos inválidos, valor no numérico o distinto de ANS** |
| **HISTORIAL**      | `Últimas 10 operaciones` | **OK [operaciones]** | **Sobran argumentos, comando inválido** |
| **ADIOS**          | `Cierra la sesión` | **OK Hasta luego** | **—** |
## Lista de códigos de error

ERR Comando desconocido: Comando enviado no existe o está vacío
ERR Número de argumentos inválidos: Faltan operandos o sobran. Ejemplo: `SUMA 8`
ERR División por cero no está permitido: Intentar dividir entre 0 en `DIV`

## Estado del servidor

Servidor privado por el ANS, es decir, es privado por cada cliente y el historial de las 10 últimas operaciones
es compartidos para todos

## Diagrama de secuencias

1. El `Servidor` abre `ServerSocket` en el puerto `6666` y expera conexiones
2. El `Cliente` abre una conexión TCP contra `localhost:6666`
3. El `Servidor` acepta el `Socket` y lo lleva a cabo un hilo independiente `ManejadorCliente`
4. El `Cliente` envía una línea con un comando
5. El hilo procesa la petición y responde `OK (resultado)` o `ERR (razón)`
6. Los pasos  4 y 5 se repiten hasta que el `Cliente` envía `ADIOS`, que es cuando el servidor responde `OK Hasta luego` o rompa el servidor

`Cliente` <--> `ManejadorCliente`<--> `Servidor` 
        conexión

## Ejemplo de sesión
C: Cliente
S: Servidor
```text
C: SUMA 4 4 2
S: OK 10.0
C: GUARDAR base ANS
S: OK base = 10.0
C: GUARDAR iva 21
S: OK iva = 21.0
C: PORC base iva
S: OK 2.1
C: DIVIDE 10 0
S: ERR División por cero no está permitido
C: RAIZ 16
S: OK 4.0
C: HISTORIAL
S: OK [127.0.0.1:41566] SUMA 4.0 4.0 2.0 = 10.0 | [127.0.0.1:41566] PORC 10.0 21.0 = 2.1 | [127.0.0.1:41566] RAIZ 16.0 = 4.0
C: ADIOS
S: OK Hasta luego
```

