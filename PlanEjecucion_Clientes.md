# Plan de Ejecución: Refactorización y CRUD de Clientes (Estilo Vault.K)

Este documento detalla los pasos necesarios para transformar la pantalla estática de `ClientDirectoryScreen.kt` en un sistema funcional conectado a la base de datos local (Room) con soporte completo para CRUD y consistencia visual.

## 1. Integración con ViewModel y Datos Reales
- [x] **Eliminar Datos Hardcoded**: Localizar la lista `clients` en `ClientListContent` y reemplazarla por la observación del `StateFlow` proveniente de `ClientViewModel`.
- [x] **Inyección de Dependencias**: Asegurar que `ClientDirectoryScreen` reciba el `ClientViewModel` (usando `viewModel()` de Compose).
- [x] **Estado de Carga**: Implementar un indicador visual (shimmer o spinner) mientras se cargan los clientes de la DB.

## 2. Implementación de Operaciones CRUD
### A. Creación (Create)
- [x] **Validación de Formulario**: En `AddClientForm`, implementar validaciones básicas (nombre no vacío, formato de email, NIT con longitud mínima).
- [x] **Conexión**: Llamar a `viewModel.addClient(client)` al presionar "GUARDAR CLIENTE".
- [x] **Feedback**: Mostrar un `SnackBar` o animación de éxito tras guardar.

### B. Lectura y Búsqueda (Read)
- [x] **Búsqueda Dinámica**: Filtrar la lista de clientes en tiempo real usando el `searchQuery` contra los campos `name` y `taxId`.
- [x] **Filtros**: Hacer funcionales los `FilterBadge` (Todos, Prioritarios, Recientes).

### C. Actualización (Update)
- [x] **Modo Edición**: Reutilizar `AddClientForm` para edición. Al seleccionar "Editar" desde una tarjeta, precargar los datos del cliente.
- [x] **DAO Update**: Asegurar que `ClientViewModel` tenga una función `updateClient`.

### D. Eliminación (Delete)
- [x] **Menú de Acciones**: Implementar el `DropdownMenu` en el icono `MoreVert` de la `AuroraClientCard`.
- [x] **Confirmación**: Mostrar un `AlertDialog` con estilo Vault.K antes de eliminar un registro.
- [x] **Conexión**: Llamar a `viewModel.deleteClient(client)`.

## 3. Consistencia Visual y Tematización (Vault.K / Aurora)
- [x] **Header dinámico**: El título cambia a "CLIENTS" en mayúsculas cian cuando se entra al formulario.
- [x] **Formulario Exacto**: Implementación del avatar circular con borde cian, botón de edición flotante y campos con iconos según la referencia visual.
- [x] **Correcciones Técnicas**: Solucionado el error de `blur` y `Icons.AutoMirrored.Filled.Send`.

## 4. Navegación e Integración
- [x] **Bottom Navigation**: Sincronizada la navegación en `MainActivity` para que el menú inferior sea funcional desde la pantalla de clientes.
- [x] **Flujo de Documentos**: Integrado `ClientDirectoryScreen` como selector de clientes para Cotizaciones y Facturas.

## Estado Final: COMPLETADO ✅
La implementación cumple con el diseño visual "Vault.K" y es totalmente funcional con la persistencia de datos.
