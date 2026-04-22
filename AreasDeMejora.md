# Áreas de Mejora y Estado del Proyecto - Click & Bill

Este documento registra las funcionalidades pendientes y el progreso de las implementaciones realizadas.

---



## ⏳ Pendientes por Implementar

### 7. Pad de Firma Digital (Validación Táctil)
*   **Objetivo:** Permitir capturar firmas sobre la pantalla para incluirlas en los documentos PDF.
*   **Próximos pasos:** Crear el lienzo de dibujo (Canvas) y la lógica de conversión a imagen.

### 9. Generación de Documentos (PDF)
*   **Objetivo:** El motor principal para crear las Facturas y Cotizaciones reales.
*   **Próximos pasos:** Crear la pantalla de "Nuevo Documento" donde se seleccionen Clientes y Productos del catálogo.

### 10. Historial y Estadísticas Reales
*   **Objetivo:** Alimentar el Dashboard con datos reales de la base de datos en lugar de datos estáticos.

---

# 📝 Notas Técnicas Pendientes (Ian)
*   **Inyección de Dependencias (Hilt):** Para limpiar la instanciación de ViewModels y DAOs.
*   **Relaciones Invoice-Items:** Estructurar las tablas para guardar copias "congeladas" de los precios al emitir facturas.
*   **Validaciones de Rango:** Bloquear facturación si se excede el rango de folios legales.
*   **Concurrencia y Atomicidad:** Asegurar que el incremento del folio sea una transacción segura antes de generar el PDF.
