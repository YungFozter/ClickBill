Generador de Facturas y Cotizaciones en Android (Kotlin)
1. Alcance del Proyecto
   El objetivo es desarrollar una aplicación nativa para Android que permita la gestión local de clientes y productos para generar documentos PDF profesionales (facturas y cotizaciones) con capacidad de firma digital y compartición directa.
2. Funcionalidades Clave
   •	Gestión de numeración independiente para Facturas y Cotizaciones.
   •	Catálogo de productos con campos personalizados.
   •	Directorio de clientes con opción de marcado como 'Clientes Primordiales'.
   •	Selección de plantillas de diseño para el PDF.
   •	Previsualización interactiva del documento antes de su generación.
   •	Captura de firma manuscrita sobre pantalla táctil para inclusión en el PDF.
   •	Integración con el sistema de compartición de Android (WhatsApp, Email, etc.).
3. Arquitectura Técnica
   Componente	Tecnología
   Lenguaje	Kotlin
   UI Framework	Jetpack Compose
   Base de Datos	Room (Almacenamiento Local)
   Motor de PDF	android.graphics.pdf.PdfDocument (Canvas)
   Inyección de Dependencias	Hilt (Recomendado)
4. Modelo de Datos (Esquema)
   Se utilizará una base de datos relacional local para asegurar la integridad de la información:
   •	Product: Almacena información técnica y precios.
   •	Customer: Registro de clientes con indicadores de prioridad.
   •	Document: Cabecera con metadatos (fecha, tipo, folio, total, firma).
   •	DocumentItem: Detalle de productos vinculados a cada documento.
5. Plan de Ejecución (Fases)
1.	Fase 1: Configuración de Arquitectura (Hilt, Room, Navigation).
2.	Fase 2: Desarrollo de CRUDs (Productos y Clientes).
3.	Fase 3: Implementación del Motor de Renderizado PDF y Firmas.
4.	Fase 4: Creación de UI de generación de facturas y lógica de folios.
5.	Fase 5: Pruebas de exportación y compartición.
