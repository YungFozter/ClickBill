# Plan de Ejecución: Refactorización y CRUD de Productos (Estilo Vault.K)

Este documento detalla los pasos para llevar el catálogo de productos al nivel visual "Vault.K" y asegurar su funcionalidad completa.

## 1. Interfaz del Catálogo (ProductCatalogScreen)
- [ ] **Header Vault.K**: Implementar el encabezado con título "PRODUCTS" en cian, icono de búsqueda e icono de menú.
- [ ] **Estado de Carga (Shimmer)**: Añadir efectos de carga para la lista de productos.
- [ ] **Filtros por Categoría**: Implementar los `FilterBadge` dinámicos basados en las categorías existentes.
- [ ] **Búsqueda Avanzada**: Refinar la búsqueda por nombre y SKU.
- [ ] **Navegación Inferior**: Integrar el `BottomNavigationBar`.

## 2. Formulario de Producto (AddProductScreen)
- [ ] **Estilo de Título**: Usar el estilo "REGISTRAR PRODUCTO" con la línea cian inferior.
- [ ] **Secciones Colapsables**: Asegurar que la gestión de inventario sea intuitiva.
- [ ] **Validaciones**: Bloquear el guardado si falta el nombre o el precio.
- [ ] **Feedback**: Añadir `Snackbar` de confirmación al guardar o eliminar.

## 3. Integración con el Sistema
- [ ] **Flujo de Selección**: Asegurar que al seleccionar un producto desde una Cotización/Factura, se añada correctamente al carrito.
- [ ] **Sincronización de Temas**: Verificar que el modo claro sea legible y estético.

## 4. Próximos Pasos
1. Refactorizar `ProductCatalogScreen.kt`.
2. Actualizar `AddProductScreen.kt`.
3. Sincronizar navegación en `MainActivity.kt`.
