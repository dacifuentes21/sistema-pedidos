# Sistema de Gestión de Pedidos y Entregas

Proyecto final de Programación Orientada a Objetos, UCAB 202715.

Programa de consola en Java para registrar clientes y productos, armar pedidos, elegir cómo se
entregan y llevarlos de CREADO a CONFIRMADO y PROCESADO (o a CANCELADO). Los datos se guardan en
memoria, así que se pierden al cerrar el programa.

## Requisitos

JDK 17 o más nuevo.

## Compilar y ejecutar

En IntelliJ IDEA:

1. Abrir la carpeta del proyecto (File > Open).
2. Clic derecho en `src` > Mark Directory as > Sources Root.
3. Abrir `src/edu/ucab/app/console/Main.java` y darle Run.

## Paquetes

- `model`: Cliente, Producto, Pedido, LineaPedido y las modalidades de entrega.
- `service`: las operaciones y las validaciones.
- `repository`: el repositorio genérico en memoria.
- `exception`: las excepciones del sistema.
- `console`: el menú y la clase `Main`.

## Ejemplo de uso

1. Registra un cliente (opción 1) y un par de productos (opción 2).
2. Crea un pedido para ese cliente en la opción 3. El sistema le pone el código P-1, P-2, etc.
3. Agrégale productos, escoge RETIRO, ESTANDAR o EXPRESS y confírmalo.
4. Procésalo y revísalo en Consultas (opción 4).
