# Servidor Multi-Usuario en Java (Multihilo)

Este proyecto implementa un servidor TCP/IP multihilo en Java que permite la conexión simultánea de múltiples clientes. Cada conexión es gestionada por un hilo independiente, lo que permite que el servidor no se bloquee mientras atiende a un usuario.

## Estructura del Proyecto

- **`MultiUserServer_4.java`**: La clase principal que inicia el `ServerSocket` en el puerto `9090` y espera conexiones en un bucle infinito.
- **`ClienteThread.java`**: La clase que extiende `Thread` y gestiona la lógica de comunicación con cada cliente individual.
- **`TestClient.java`**: Un cliente sencillo para realizar pruebas de conexión rápidas.

## Características

- **Conexiones Concurrentes**: Utiliza hilos (`Thread`) para manejar varios clientes al mismo tiempo.
- **Persistencia**: La conexión con el cliente permanece abierta para enviar múltiples mensajes.
- **Protocolo de Cierre**: Si el cliente envía la palabra `cerrar` (case-insensitive), el servidor finaliza esa sesión específica.
- **Feedback**: El servidor devuelve un eco de cada mensaje recibido para confirmar la comunicación.

## Requisitos

- Java JDK 8 o superior instalado.
- (Opcional) Un cliente Telnet o el cliente de prueba incluido.

## Cómo Ejecutar

### 1. Compilación
Desde la raíz del proyecto, ejecuta:
```powershell
javac src/main/java/*.java -d .
```

### 2. Iniciar el Servidor
```powershell
java MultiUserServer_4
```

### 3. Conectar un Cliente
Puedes usar el cliente de prueba incluido:
```powershell
java TestClient
```
O usar Telnet desde una terminal:
```powershell
telnet localhost 9090
```

## Ejemplo de Interacción
```text
Servidor: Hola Cliente...
Cliente: Hola servidor
Servidor: Servidor recibió: Hola servidor
Cliente: cerrar
Servidor: Adiós...
(Conexión cerrada)
```

---
*Desarrollado como práctica de Sockets y Programación Concurrente.*
