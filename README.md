# RoquiGames App

RoquiGames es una aplicación para la gestión de una tienda especializada en
videojuegos retro, que ofrece sus juegos tanto para la venta como para el alquiler.

Aplicación Android hecha en Kotlin con Jetpack Compose y arquitectura MVVM.
Consume la API REST que está en: https://github.com/Adrian0519/RoquiGamesApi

## Requisitos

- Android Studio con un emulador creado
- La API de RoquiGames arrancada (ver su README)

## Configuración

### 1. Arrancar la API

La aplicación no funciona sin la API. Seguir los pasos del README de la API
y comprobar que queda en `http://localhost:8080`.

### 2. Dirección de la API

La dirección está en `BASE_URL`, dentro de la clase `RetrofitClient`
(`data/remote`), y es `http://localhost:8080/`.

Dentro del emulador, `localhost` es el propio emulador, no el ordenador donde
corre la API. Por eso hay que redirigir el puerto 8080 del emulador al 8080 del
ordenador con `adb`, la herramienta de Android que comunica el ordenador con el
emulador.

Con el emulador abierto, desde PowerShell en la carpeta del proyecto:

```powershell
$env:Path += ";$env:LOCALAPPDATA\Android\Sdk\platform-tools"
adb reverse tcp:8080 tcp:8080
```

- El primer comando añade la carpeta de `adb` a la ruta de la terminal, porque
  Android Studio la instala pero no la añade al sistema. Solo vale para esa
  ventana de PowerShell.
- El segundo hace la redirección. Si todo va bien, responde `8080`.

La redirección dura hasta que se cierra Android Studio o se reinicia el emulador.
En ese caso hay que repetir los dos comandos.

### 3. Ejecutar la aplicación

Abrir la carpeta del proyecto en Android Studio, esperar a que termine de
sincronizar Gradle y ejecutarla en el emulador.

## Funcionalidades por rol

| Rol | Qué puede hacer |
|---|---|
| Invitado | Ver el catálogo con filtros y la ficha de cada juego |
| Cliente | Lo mismo que el invitado, y además comprar y alquilar desde el carrito |
| Empleado | Lo mismo que el invitado, y además crear juegos con su portada y añadir ejemplares |
| Administrador | Lo mismo que el empleado, y además crear cuentas de empleado |

Todos los usuarios con sesión iniciada tienen una pantalla de perfil, donde se
muestran su nombre y su rol y desde la que pueden cerrar sesión.

## Usuarios de prueba

| Email | Contraseña | Rol |
|---|---|---|
| carlos@example.com | Carlos123 | CLIENTE |
| laura@example.com | Laura123 | CLIENTE |
| miguel@example.com | Miguel123 | EMPLEADO |
| admin@example.com | Admin123 | ADMIN |