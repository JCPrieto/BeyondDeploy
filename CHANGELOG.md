# Changelog

## 1.1.2 - 2026-07-05

- Mejora de las notificaciones de escritorio con icono y nombre de aplicacion consistentes mediante `two-slices` y
  soporte D-Bus nativo en Linux con `dbus-java`.
- Inicializacion perezosa de `Growls` para que las notificaciones lanzadas desde tests o flujos parciales usen la
  configuracion de `BeyondDeploy` y no los valores por defecto de la libreria.
- Refactor del arranque de `BeyondDeploy` para separar la carga de configuracion de la creacion de ventanas, aumentando
  la cobertura unitaria de las ramas de configuracion inicial, configuracion existente y error de carga.
- Manejo mas preciso de `ExecutionException` e `InterruptedException` en consultas de nueva version y carga de versiones
  de archivos S3, preservando correctamente el estado de interrupcion del hilo.
- Refuerzos de mantenimiento y seguridad: acciones de release fijadas a SHA completo, actualizacion de Gradle Wrapper a
  9.6.0 y actualizacion de Jackson, Commons IO, Mockito y plugin SonarQube.
- Documentacion de `dbus-java` en README y dialogo "Acerca de".

## 1.1.1 - 2026-07-04

- Eliminacion de la dependencia obsoleta `javax.xml.bind:jaxb-api`, que ya no se usaba en el codigo ni en tests.
- Ampliacion de tests unitarios para utilidades de configuracion, cifrado y descargas de GitHub Releases.
- Limpieza del README para retirar el ToDo de actualizacion de `xml.bind`, ya resuelto mediante eliminacion de la
  dependencia innecesaria.

## 1.1.0 - 2026-06-23

- Migracion de la integracion con Amazon S3 al AWS SDK for Java 2.x, incluyendo clientes `S3Client`/`S3AsyncClient`,
  modelos de region del SDK v2 y manejo de excepciones actualizado.
- Recuperacion de la barra de progreso en subidas mediante `S3TransferManager` y listeners de transferencia del SDK v2.
- Sustitucion del sistema de notificaciones basado en `SystemTray`/`notify-send` por `two-slices`, eliminando el
  requisito directo de LibNotify en Linux.
- Compatibilidad de configuraciones existentes con regiones legacy del SDK v1 (`EU_WEST_1`, etc.) normalizandolas al
  formato de region del SDK v2.
- Ampliacion de tests unitarios para S3, flujo de subidas en `Explorador` y el dialogo "Acerca de"; tambien se acotan
  hotspots Sonar en cifrado legacy y credenciales configuradas por usuario.

## 1.0.0 - 2026-03-03

- Nuevo pipeline de release multiplataforma: generacion automatica de instaladores nativos `.deb` (Linux), `.msi` (
  Windows) y `.dmg` (macOS) desde GitHub Actions.
- Publicacion automatica del paquete `.deb` en el repositorio APT `jklabs-apt-repo` mediante `repository_dispatch`.
- Nuevo soporte de empaquetado Linux con recursos de `jpackage` (`.desktop`, `metainfo`, scripts `postinst/prerm/postrm`
  e icono dedicado).
- Correccion del proveedor de credenciales en Windows para usar bindings Unicode (`CredReadW`/`CredWriteW`) y
  verificacion defensiva de disponibilidad de API.
- Actualizacion de dependencias: `jna`/`jna-platform` 5.18.1, `jackson-databind` 2.21.1, `mockito-core` 5.22.0 y plugin
  `org.sonarqube` 7.2.2.6593.

## 0.13.1 - 2026-02-07

- Logging reforzado: logs en rutas de datos por sistema operativo, rotacion por tamano y limpieza segura por
  tamano/retencion.
- Nuevos tests unitarios de `Logger` para validar eliminacion de logs vacios y antiguos.
- Actualizacion de wrapper de Gradle a 9.3.1.
- Actualizacion de `mockito-core` a 5.21.0.
- Nuevo workflow de GitHub Actions para build y analisis SonarQube.
- Actualizacion del plugin SonarQube en Gradle a 7.1.0.6387.

## 0.13.0 - 2026-02-06

- Nuevo almacenamiento seguro de credenciales con proveedores nativos por sistema operativo (Windows Credential Manager,
  macOS Keychain, Linux Secret Tool) y fallback con password PBKDF2.
- Migracion automatica de datos legados al nuevo vault cifrado (AES-GCM) con metadatos de proveedor y gestion de
  rotacion de password.
- Nueva UI de configuracion de almacenamiento seguro e integracion en la configuracion principal para gestionar
  proveedor activo y disponibilidad.
- Refactor de descargas de GitHub Releases con mejor separacion de responsabilidades, inyeccion para pruebas, resolucion
  robusta de assets/version y manejo de errores.
- Dependencias ampliadas con JNA/JNA Platform para soporte multiplataforma de almacenamiento seguro y tests unitarios
  actualizados.

## 0.12.0 - 2026-01-28

- Barra de progreso visible solo durante transferencias y refresco incremental en subidas/descargas.
- Subidas/descargas en background para evitar bloqueos de UI.
- Reutilizacion de cliente S3 y TransferManager para transferencias grandes.
- Actualizacion de dependencias (Jackson, JUnit, SonarQube) y wrapper de Gradle 9.3.0.
- Tests unitarios ampliados para utilidades S3 y flujo de subidas en Explorador.

## 0.11.0 - 2026-01-27

- Requisito de Java actualizado a 21 y toolchain ajustada en Gradle.
- Paginacion de versiones en S3 con carga bajo demanda en el menu contextual.
- Manejo de errores S3/GitHub mas detallado y mensajes de usuario ampliados.
- Tests unitarios para cifrado y utilidades S3 con soporte Mockito.

## 0.10.1

- Inicializacion de UI en EDT y tareas de red/configuracion en background para evitar bloqueos.
- Manejo tolerante de cambios en la API de GitHub Releases (campos desconocidos).
- Desactivacion del aviso de deprecacion del AWS SDK v1 en arranque.

## 0.10.0

- Migracion del sistema de actualizacion a GitHub Releases.
- Eliminacion de dependencia y credenciales de Firebase.
- Workflow de tests y publicacion de releases.
- Version centralizada en Gradle.

## 0.9.1

- Actualizacion de dependencias: commons-lang3 a 3.18.0 y firebase-admin a 9.7.0.

## 0.9.0

- Drag and drop de archivos.
- Homogeneizacion del tamano de los elementos del explorador de archivos y carpetas.
- Scroll vertical cuando es necesario.
- Guardado de la ruta del ultimo archivo subido para futuras subidas.
- Correciones de seguridad y estabilidad.

## 0.8.0

- Opcion de descarga de una version anterior.
- Mensaje de confirmacion antes de eliminar un archivo o version.

## 0.7.0

- Mostrar versiones anteriores de un archivo para volver a una version anterior.

## 0.6.0

- Permitir dar permisos a otras cuentas AWS para acceso a los archivos subidos al bucket.

## 0.5.4

- Correciones de seguridad y estabilidad.

## 0.5.3

- Correciones de seguridad.

## 0.5.2

- Actualizacion de seguridad de dependencias.

## 0.5.1

- Actualizacion de seguridad de la libreria de Jackson.

## 0.5.0

- Eliminacion de dependencia de Java-Gnome por innecesaria.

## 0.4.1

- Compatibilidad con entornos de escritorio Linux no GTK.

## 0.4.0

- A partir de esta version es necesario Java 11.
- Eliminacion de ControlFX por incompatibilidades con OpenJDK 11.
- Uso de Systray en Windows y Java-Gnome en Linux (requiere libNotify en el sistema).

## 0.3.1

- Correccion de error al tratar los archivos JSON de configuracion.

## 0.3.0

- Eliminacion del icono de Systray por incompatibilidad con Gnome3.
- Uso de ControlsFX para mostrar notificaciones.

## 0.2.2

- Icono para archivos comprimidos.
- Cambio de color de iconos de subida y bajada para fondos claros.

## 0.2.1

- Eliminacion de archivos de logs vacios.

## 0.2.0

- Anadir menu contextual en archivos para descargarlos o eliminarlos.

## 0.1.1

- Mostrar cursor de ocupado mientras se sube un archivo.

## 0.1.0

- Sincronizacion continua de las carpetas.
