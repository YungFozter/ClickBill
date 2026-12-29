<p align="center">
  <img src="https://raw.githubusercontent.com/YungFozter/ClickBill/main/app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" alt="Click & Bill" width="112">
</p>

<h1 align="center">Click &amp; Bill</h1>

<p align="center">
  <strong>Ventas y documentos comerciales desde tu celular.</strong><br>
  Aplicación Android para organizar clientes y productos, preparar facturas y cotizaciones, y configurar folios y formatos de moneda.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android 8 o superior">
  <img src="https://img.shields.io/badge/Kotlin-2.1-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose y Material 3">
  <img src="https://img.shields.io/badge/Room-base%20local-546E7A?style=for-the-badge&logo=android&logoColor=white" alt="Room">
</p>

<p align="center">
  <a href="#qué-es-click--bill">Acerca del proyecto</a> ·
  <a href="#flujo-de-trabajo">Flujo de trabajo</a> ·
  <a href="#funcionalidades">Funcionalidades</a> ·
  <a href="#ejecución">Ejecución</a>
</p>

---

## ¿Qué es Click & Bill?

Click & Bill es un proyecto de aplicación Android pensado para emprendedores y pequeños negocios que necesitan mantener a mano su catálogo y directorio de clientes, y preparar documentos comerciales desde el teléfono. Su interfaz usa una estética oscura tipo **Aurora**, con acentos azules y cian, tarjetas translúcidas y navegación inferior.

La aplicación está desarrollada con Kotlin y Jetpack Compose. Los datos del catálogo de productos y los clientes se guardan localmente con Room; las preferencias de folios, moneda y apariencia se guardan en el dispositivo.

## Flujo de trabajo

```mermaid
flowchart LR
    A[Dashboard] --> B[Seleccionar factura o cotización]
    B --> C[Elegir cliente]
    C --> D[Agregar productos y cantidades]
    D --> E[Calcular subtotal, impuesto y total]
    E --> F[Consultar folio configurado]
    F --> G[Acción final del documento]
    A --> H[Administrar productos]
    A --> I[Administrar clientes]
    A --> J[Configurar folios, moneda y plantilla]
    A --> K[Exportar o importar respaldo local]
```

## Funcionalidades implementadas

- **Dashboard:** resumen visual y accesos rápidos para iniciar una factura o cotización.
- **Directorio de clientes:** alta, edición, búsqueda y administración de contactos; permite marcar clientes prioritarios.
- **Catálogo de productos y servicios:** búsqueda, registro y mantenimiento de artículos, precios y datos de inventario.
- **Formulario de documentos:** selección de cliente y productos, cantidades, subtotal, impuesto y total.
- **Folios y numeración:** prefijos, relleno con ceros, numeración independiente para facturas y cotizaciones, rangos y opciones de reinicio.
- **Moneda y formato:** ajustes regionales para mostrar importes.
- **Plantilla PDF:** pantalla para configurar elementos visuales y datos del pie de página.
- **Respaldos locales:** exportación e importación de una copia de la base de datos de la aplicación.
- **Tema visual:** interfaz oscura Aurora y componentes basados en Material Design 3.

## Estado actual de facturas y cotizaciones

El proyecto incluye la interfaz para preparar una factura o cotización y calcular sus importes. En el código actual, la acción final incrementa el folio y vuelve al dashboard; todavía no está conectada a guardar el documento ni a generar o compartir un PDF. La pantalla de plantilla permite configurar opciones visuales, pero no completa ese flujo de generación.

La configuración de folios o datos fiscales **no garantiza por sí sola el cumplimiento tributario ni la emisión de una factura electrónica autorizada**. Antes de usar documentos en operaciones reales, verifica los requisitos de facturación de tu país y conecta el flujo con el proveedor o servicio tributario que corresponda.

## Tecnologías

- **Lenguaje:** Kotlin 2.1.
- **Interfaz:** Jetpack Compose y Material Design 3.
- **Navegación:** Navigation Compose.
- **Persistencia local:** Room para productos y clientes; SharedPreferences para preferencias de la aplicación.
- **Imágenes:** Coil.
- **Build:** Android Gradle Plugin y Gradle Wrapper.

## Requisitos

- Android Studio con soporte para Kotlin y Jetpack Compose.
- JDK 17 para el Android Gradle Plugin configurado.
- Android SDK 35 para compilar.
- Dispositivo o emulador Android 8.0 (API 26) o superior para ejecutar la aplicación.

## Ejecución

1. Clona el repositorio:

   ```bash
   git clone https://github.com/YungFozter/ClickBill.git
   ```

2. Abre la carpeta `ClickBill` en Android Studio y espera a que Gradle sincronice el proyecto.
3. Selecciona un emulador con Android 8.0 o superior, o conecta un dispositivo con depuración USB habilitada.
4. Ejecuta la configuración `app` desde Android Studio.

También puedes compilar desde la terminal con el Gradle Wrapper:

```bash
# Linux / macOS
./gradlew assembleDebug

# Windows
 gradlew.bat assembleDebug
```

El APK de depuración se genera en `app/build/outputs/apk/debug/`.

> **Compatibilidad de Gradle:** el repositorio declara Android Gradle Plugin 8.7.3 y Gradle Wrapper 9.3.1. Si la sincronización o compilación falla por incompatibilidad entre esas versiones, alinea el Wrapper con una versión admitida por el plugin o actualiza el plugin junto con sus dependencias.

## Estructura del proyecto

```text
.
├── app/src/main/java/com/example/clickbill/
│   ├── data/                 # Base de datos Room, modelos y DAO
│   ├── ui/                   # Pantallas y componentes Compose
│   ├── viewmodel/            # Estado y lógica de las pantallas
│   └── MainActivity.kt       # Entrada y navegación de la aplicación
├── app/src/main/res/         # Iconos, temas y recursos Android
├── app/src/test/             # Pruebas unitarias
├── app/src/androidTest/      # Pruebas instrumentadas
├── gradle/                   # Versiones y configuración del Wrapper
├── DOCUMENTACION.md          # Resumen técnico del proyecto
├── InstruccionesPantallas.md # Descripción visual de las pantallas
└── app/build.gradle.kts      # Configuración del módulo Android
```

## Documentación adicional

- [Documentación general](DOCUMENTACION.md)
- [Instrucciones de pantallas](InstruccionesPantallas.md)
- [Guía de estilo visual](DescripcionEstilo.md)
- [Plan de ejecución](PlanDeEjecucion.md)

---

<p align="center">
  Proyecto Android desarrollado con Kotlin y Jetpack Compose · <a href="https://github.com/YungFozter/ClickBill">Ver el código fuente</a>
</p>
