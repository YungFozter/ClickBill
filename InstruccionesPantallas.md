# Click & Bill - Informe Detallado de Pantallas

Este documento proporciona una descripción técnica y visual exhaustiva de las pantallas que componen la aplicación **Click & Bill**. La interfaz sigue una estética **"Aurora Dark"**, caracterizada por fondos profundos, gradientes radiales y elementos con efectos de iluminación técnica (neón/cian).

---

## 🎨 Identidad Visual y Estilo

### Paleta de Colores (Theme)
- **Fondo Principal:** `#1A1C1C` (Gris casi negro profundo).
- **Acento Primario (Aurora):** `#003178` (Azul profundo utilizado en gradientes).
- **Acento Secundario (Tech/Cian):** `#4DD0E1` (Utilizado para iconos, bordes activos y botones destacados).
- **Contenedores:** `#0D47A1` (Azul real para botones de acción principal y superficies elevadas).
- **Texto:** `#FFFFFF` (Blanco puro) y `#93F1FF` (Cian suave para etiquetas secundarias).

### Tipografía
- **Fuente:** Sistema Default (Sans Serif).
- **Títulos:** `FontWeight.Bold`, `letterSpacing = (-1).sp` para un look moderno y compacto.
- **Etiquetas:** `FontWeight.Bold`, `letterSpacing = 2.sp`, `fontSize = 10-12.sp` (Estilo técnico/profesional).

---

## 📱 Descripción de Pantallas

### 1. Splash Screen
Pantalla de bienvenida con una animación de trazado vectorial.
- **Visual:** Un fondo que transiciona de azul oscuro a un tono más claro mediante un gradiente radial animado.
- **Animación:** Se dibuja el contorno de una factura y una marca de verificación (checkmark) en color cian neón utilizando `PathMeasure`.
- **Texto:** "Click & Bill" aparece con un efecto de fade-in al finalizar el trazo.

### 2. Dashboard (Tablero Principal) - `DashboardScreen2`
El centro neurálgico de la aplicación, diseñado para ofrecer información rápida.
- **Efectos Visuales:**
    - **Fondo Aurora:** Gradiente radial animado que simula luces de aurora boreal.
    - **Tarjeta de Resumen:** Incluye un efecto de **shimmer** (barrido de luz) constante y un gradiente radial que sigue un movimiento suave.
    - **Gráfico de Barras:** Barras animadas que crecen al entrar en la pantalla para mostrar el flujo de facturación.
- **Funcionalidad:**
    - Visualización de facturado mensual con porcentajes de crecimiento.
    - Acceso rápido a "Nueva Factura" y "Nueva Cotización" mediante tarjetas de gran tamaño.
    - Drawer (Menú lateral) traslúcido con acceso a perfil, folios y ajustes.

### 3. Directorio de Clientes - `ClientDirectoryScreen`
Gestión de base de datos de contactos con un enfoque en la legibilidad.
- **Visual:** Lista de tarjetas (`Cards`) con bordes sutiles. Los clientes marcados como **"Primordiales"** destacan con un borde cian brillante y una sombra proyectada (efecto glow).
- **Componentes:**
    - Barra de búsqueda integrada con estilo traslúcido.
    - Filtros rápidos por categorías (Todos, Primordiales, Recientes).
    - Formulario de creación con campos de texto personalizados (estilo minimalista, solo línea inferior).
- **Interacción:** Transiciones suaves entre la lista y el formulario de "Nuevo Cliente" usando `AnimatedContent`.

### 4. Catálogo de Productos - `ProductCatalogScreen`
Inventario local para agilizar la creación de documentos.
- **Visual:** Tarjetas compactas que muestran el nombre, SKU, precio y stock.
- **Efectos:** Uso de iconos temáticos (Cajas, Herramientas) con acentos en color cian.
- **Funcionalidad:**
    - Búsqueda en tiempo real.
    - Diferenciación visual entre productos y servicios.
    - Floating Action Button (FAB) estilizado para agregar nuevos items.

### 5. Folios y Numeración - `FoliosScreen`
Configuración técnica para el control legal y correlativo de documentos.
- **Visual:** Estética de "Panel de Control" con switches y campos de entrada numéricos.
- **Funcionalidad:**
    - Configuración de prefijos (Ej: "FAC-").
    - Control de ceros a la izquierda y resolución legal.
    - Vista previa dinámica del formato del folio en tiempo real.

### 6. Perfil del Emisor (Diálogo)
Gestionado mediante un `Dialog` personalizado en el Dashboard.
- **Visual:** Contenedor con esquinas muy redondeadas (`32.dp`) y fondo oscuro traslúcido.
- **Funcionalidad:**
    - Carga de logo empresarial (se guarda internamente en la app).
    - Edición de NIT/ID, dirección y teléfono del negocio.

---

## 🛠️ Detalles Técnicos de UI
- **Sombras:** Se utilizan sombras de color (Cyan/Blue) en lugar de negro para reforzar el estilo neón.
- **Blur:** Uso de `Modifier.blur()` en capas de fondo para crear profundidad.
- **Bordes:** Bordes finos (`0.5.dp` a `1.dp`) con baja opacidad para delimitar secciones sin recargar la vista.
- **Navegación:** `NavigationBar` inferior con iconos minimalistas y un indicador de selección en cian traslúcido.
