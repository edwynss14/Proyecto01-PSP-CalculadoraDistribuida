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


| Comando y formato      | Descripción | Respuesta correcta | Posibles errores                                                                                                          |
|:-----------------------|:-----------:|:------------------:|:--------------------------------------------------------------------------------------------------------------------------|
| **SUMA 2 3**           |    `2+3`    |       **5**        | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido**                  |
| **RESTA**              |    `7-4`    |       **3**        | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido**                  |
| **MULTIPLICACIÓN**     |    `3*3`    |       **9**        | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido**                  |
| **DIVISIÓN**           |   `10/2`    |       **5**        | **Cadena de textos o carácteres especiales, detener ejecución antes de una respuesta, comando inválido, dividir entre 0** |
                                                                                 |

## Lista de códigos de error

ERR_COMANDO: Comando desconocido
ERR_ARGUMENTOS: Faltan operandos. Ejemplo: `SUMA 8`
ERR_OPERANDO: Uno de los operandos no es un número válido
ERR_DIV_CERO: Intetar dividir entre 0 en `DIV`
ERR_SIN_ANS: Intentar usar ANS en una operación cuando el cliente no ha hecho ningún cálculo válido

## Estado del servidor

Servidor privado por el ANS, es decir, es privado por cada cliente y el historial de las 10 últimas operaciones
es compartidos para todos

## Diagrama de secuencias

`Cliente` <--> `Servidor` 
        conexión
## Ejemplo de sesión

