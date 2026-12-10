# Calculadora Distribuida

## Compilación y ejecución

Para compilar primero ejecutamos el servidor, es decir, lo encedemos. Una vez ejecutado pasamos al cliente,
sin embargo para ello hay dos formas:

- Abrir una terminal y escribir `nc localhost 6666`, a partir de ahí ya escribimos los comandos
- Ejecutar el cliente en el propio IDE y realizar las pruebas en la terminal integrada.

### Por terminal
Desde la raíz del proyecto, compilamos las clases y ejecutamos primero el servidor:

```bash
javac src/*.java
java -cp src Servidor
```
o

``javac Servidor.java ManejadorCliente.java Cliente.java``

y ejecutamos con

``java Servidor`` y ``java Cliente``


## Ejemplos de ejecución.

```text
edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
SUMA 4 4
OK 8.0
HISTORIAL
OK [127.0.0.1:45338] RESTA 10.0 8.0 = 2.0 | [127.0.0.1:41566] SUMA 4.0 4.0 = 8.0
SUMA ANS 1
OK 9.0
HISTORTIAL
ERR Comando desconocido
HISTORIAL
OK [127.0.0.1:45338] RESTA 10.0 8.0 = 2.0 | [127.0.0.1:41566] SUMA 4.0 4.0 = 8.0 | [127.0.0.1:45338] SUMA 2.0 1.0 = 3.0 | [127.0.0.1:41566] SUMA 8.0 1.0 = 9.0

edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
RESTA 10 8
OK 2.0
HISTORIAL
OK [127.0.0.1:45338] RESTA 10.0 8.0 = 2.0 | [127.0.0.1:41566] SUMA 4.0 4.0 = 8.0
SUMA ANS 1
OK 3.0
SUMA 4 4
OK 8.0
MULTIPLICA  4 193
OK 772.0
SUMA 37u4
ERR Número de argumentos inválidos
SUMA 2 2 
OK 4.0
SUMA 847 8373 
OK 9220.0
DIVIDE 2 2
OK 1.0
DIVIDE 35 2
OK 17.5
MULTIPLICA 8 9
OK 72.0
historial
OK [127.0.0.1:41566] SUMA 4.0 4.0 = 8.0 | [127.0.0.1:45338] SUMA 2.0 1.0 = 3.0 | [127.0.0.1:41566] SUMA 8.0 1.0 = 9.0 | [127.0.0.1:45338] SUMA 4.0 4.0 = 8.0 | [127.0.0.1:45338] MULTIPLICA 4.0 193.0 = 772.0 | [127.0.0.1:45338] SUMA 2.0 2.0 = 4.0 | [127.0.0.1:45338] SUMA 847.0 8373.0 = 9220.0 | [127.0.0.1:45338] DIVIDE 2.0 2.0 = 1.0 | [127.0.0.1:45338] DIVIDE 35.0 2.0 = 17.5 | [127.0.0.1:45338] MULTIPLICA 8.0 9.0 = 72.0

edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
HISTORIAL
OK [127.0.0.1:45338] RESTA 10.0 8.0 = 2.0 | [127.0.0.1:41566] SUMA 4.0 4.0 = 8.0 | [127.0.0.1:45338] SUMA 2.0 1.0 = 3.0 | [127.0.0.1:41566] SUMA 8.0 1.0 = 9.0
ef
ERR Comando desconocido
fe
ERR Comando desconocido
f
ERR Comando desconocido
e
ERR Comando desconocido
f
ERR Comando desconocido
ef
ERR Comando desconocido
ef
ERR Comando desconocido
ef
ERR Comando desconocido
ADIOS
OK Hasta luego
^C
edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ 
```

**Servidor con más operandos**

```text
edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
MAX 4 5 9
OK 9.0
MEDIA ans 9 8 4 2
OK 6.4
MAX POT 2 10
ERR Los operandos deben ser números válidos
POT 2 10
OK 1024.0
PORC 2 34
OK 0.68
```

**Servidor lleno**

```text
edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
ERR Servidor lleno
```

**Servidor con GUARDAR**

```text
edwyn@edwyn-HP-Pavilion-Notebook-15-bc5xxx:~$ nc localhost 6666
SUMA 3 4
OK 7.0
GUARDAR base ANS 
OK base = 7.0
GUARDAR iva 21
OK iva = 21.0
MUTIPLICA base iva
ERR Comando desconocido
MULTIPLICA base iva
OK 147.0
```


## Fallos

Para romper el servidor, realicé una prueba en la que consiste en ejecutar el cliente desde el IDE y luego también 
en la terminal. 
Solución: hilo ManejadorCliente



## Declaración de uso de IA
- Herramienta IA: Gemini
- Problema: dudas de como utilizar el hilo sobre el proyecto, es decir, servidores como lo implemento
- Solución: Es prácticamente casi el mismo código que tenía anteriormente en el servidor, solo que implementado
en la clase hilo, solo a diferencia de que ahí van todos los flujos de textos y lee lo que escribe el cliente,
de ahí se instancia el hilo en el servidor y pueda aceptar a más clientes. Sobre el synchronized como son varios hilos
que se ejecutan simultáneamente que leen y modifican el historial en el Servidor, se utiliza para evitar que dos hilos se alteren
a la vez

- Problema: Duda de bucles con arrays dentro de un array al momento de meter más operandos
- Solución: Gemini decía que estaba metiendo un bucle partes.lenght cuando era nums.lenght, ya que solo nos interesa coger valores númericos,
a mayores de que son bucles anidados, ya estaba comprobando si se cumplía la condición de números de argumentos

- Problema: Como gestionar "GUARDAR" de una manera que pudiera implementar en declarar los números
- Solución: Crear dos arraylist, y de ahí usar los métodos index, de las posiciones y comprobar. (Lo más díficil para mí ha sido gestionar "guardar", quiero mejorar mi nivel en ese sentido)