# Guía de Estilo Visual - Click & Bill

Este documento describe la identidad visual de la aplicación **Click & Bill**, centrada en una estética moderna, premium y tecnológica, inspirada en el concepto "Aurora".

## 🎨 Paleta de Colores

La aplicación utiliza un esquema de colores oscuros con acentos vibrantes para lograr un aspecto de alta gama.

### Colores Base (Fondo)
*   **Fondo Principal (Aurora):** Un gradiente radial que fluye desde un azul profundo (`#003178`) hacia un gris casi negro (`#1A1C1C`).
*   **Contenedores:** Gris oscuro translúcido (`#1A1C1C` con alpha variable) para efectos de *Glassmorphism*.

### Colores de Acento
*   **Cian Tecnológico (`#4DD0E1`):** Utilizado para iconos, etiquetas importantes, bordes de enfoque y detalles que requieren atención.
*   **Azul Real (`#0D47A1`):** Color principal para botones de acción (como "Guardar") y elementos destacados del inventario.
*   **Blanco Puro / Off-White:** Utilizado para el texto principal y superficies con baja opacidad para crear profundidad.

---

## 🖋️ Tipografía

Se utiliza la fuente por defecto del sistema (Roboto/Inter) con un enfoque en la jerarquía visual clara:

*   **Títulos de Pantalla:** Estilo `titleMedium`, peso `Bold`, color Blanco.
*   **Etiquetas de Campos (Labels):** Tamaño `labelSmall`, peso `Bold`, en mayúsculas, con espaciado de letras (`letterSpacing`) de 1.sp a 2.sp para un look moderno y "limpio". Color: Cian (`#4DD0E1`) con transparencia.
*   **Campos de Entrada (Inputs):** Texto en blanco, peso `Normal` o `Medium`, sobre fondos oscuros translúcidos.
*   **Cifras Monetarias:** En pantallas de precios se utilizan tamaños grandes (`headlineLarge`, ~40.sp) con peso `Bold` para máxima legibilidad.

---

## ✨ Elementos de Diseño (UI/UX)

### Glassmorphism y Profundidad
*   **Transparencias:** Las tarjetas y campos utilizan fondos con `Color.White.copy(alpha = 0.05f)` para dejar ver sutilmente el gradiente del fondo.
*   **Bordes:** Bordes finos (1.dp) con baja opacidad (`alpha = 0.1f`) que definen las formas sin sobrecargar la vista.
*   **Sombras:** Uso de sombras suaves (`shadow`) con colores de acento (como el Azul Real) para dar un efecto de brillo neón a los botones principales.

### Formas y Geometría
*   **Esquinas Redondeadas:** Se favorece el uso de radios grandes (`20.dp`, `24.dp`, `32.dp`) para dar una sensación orgánica y amigable.
*   **Iconografía:** Iconos de Material Design redondeados, principalmente en color Cian para mantener la coherencia.

### Patrones Visuales
*   **Hero Pattern:** Uso de un patrón de puntos suaves en el fondo (simulado mediante un Canvas) que añade una textura técnica sutil detrás de la información.

---

## 📱 Componentes Premium Personalizados

1.  **PremiumTextField:** Campos de entrada con etiquetas estilizadas y fondos translúcidos.
2.  **PremiumDropdown:** Menús desplegables que mantienen la estética oscura y bordes definidos.
3.  **Tarjetas de Inventario/Precios:** Superficies con bordes iluminados y organización clara mediante iconos destacados en cajas de color.
