# Documentación técnica — Hotel Sol y Descanso

## 1. Descripción general

App Android nativa (Java) para que el personal de un hotel gestione habitaciones, clientes, reservas y facturas. Todo funciona sin conexión: los datos viven en el almacenamiento interno del dispositivo.

## 2. Flujo de navegación

```mermaid
flowchart TD
    S[SplashActivity] --> M[MainActivity]
    M --> L[LoginActivity]
    M --> R[RegistroActivity]
    L --> H[HomeActivity]
    H --> RES[ReservasActivity]
    H --> HAB[HabitacionesActivity]
    H --> FAC[FacturasActivity]
    H --> EP[EditarPerfilActivity]
    RES --> RR[RealizarReservaActivity]
    RES --> BR[BuscarReservaActivity]
    RES --> CR[CancelarReservasActivity]
    HAB --> VH[VerHabitacionesActivity]
    HAB --> BH[BuscarHabitacionActivity]
    HAB --> RH[RegistrarHabitacionActivity]
    FAC --> GF[GenerarFacturaActivity]
    FAC --> VF[VerFacturasActivity]
```

La navegación entre secciones principales se centraliza en `BottomNavHelper`, que también configura el menú lateral. Así la barra inferior no se repite en cada Activity.

## 3. Modelo de datos

```mermaid
classDiagram
    class Cliente {
        String cedula
        String nombres
        String apellidos
        String telefono
        String correo
    }
    class Habitacion {
        int numero
        TipoHabitacion tipo
        EstadoHabitacion estado
        getCodigo() String
        getTarifaBase() BigDecimal
    }
    class Reserva {
        String idReserva
        String cliente
        int numeroHabitacion
        LocalDate fechaEntrada
        LocalDate fechaSalida
        EstadoReserva estado
        BigDecimal total
        seSolapa() boolean
    }
    class Factura {
        String idFactura
        BigDecimal subtotal
        BigDecimal iva
        BigDecimal descuento
        BigDecimal total
        LocalDate fecha
    }
    class TipoHabitacion {
        <<enumeration>>
        INDIVIDUAL
        DOBLE
        FAMILIAR
    }
    Factura --> Cliente
    Factura --> "1..*" Reserva
    Reserva ..> Habitacion : numeroHabitacion
    Reserva ..> Cliente : nombre completo
    Habitacion --> TipoHabitacion
```

### Enums

| Enum | Valores |
|---|---|
| `TipoHabitacion` | `INDIVIDUAL` ($20.00), `DOBLE` ($35.00), `FAMILIAR` ($80.00) por noche |
| `EstadoHabitacion` | `DISPONIBLE`, `RESERVADA`, `OCUPADA`, `MANTENIMIENTO` |
| `EstadoReserva` | `ACTIVA`, `FINALIZADA`, `CANCELADA` |

### Tabla SQLite `usuarios`

| Columna | Tipo | Restricción |
|---|---|---|
| `identificacion` | TEXT | PRIMARY KEY |
| `nombres` | TEXT | NOT NULL |
| `apellidos` | TEXT | NOT NULL |
| `cargo` | TEXT | NOT NULL |
| `contrasena` | TEXT | NOT NULL |

### Archivos de persistencia

| Archivo | Contenido |
|---|---|
| `habitaciones.dat` | `ArrayList<Habitacion>` |
| `clientes.dat` | `ArrayList<Cliente>` |
| `reservas.dat` | `ArrayList<Reserva>` |
| `facturas.dat` | `ArrayList<Factura>` |

`PersistenciaUtil` guarda y carga cualquier `ArrayList<T extends Serializable>` en `filesDir`. Cada Gestor lo usa con su propio archivo.

## 4. Reglas de negocio

- **Precio de una reserva:** `tarifa base × número de noches`.
- **IVA:** 15 % sobre el subtotal. `Total = subtotal + IVA − descuento`, redondeado a 2 decimales (`HALF_UP`).
- **Solapamiento:** no se puede reservar una habitación que ya tenga una reserva `ACTIVA` en fechas que se crucen (`Reserva.seSolapa`).
- **Fechas:** no se permiten fechas anteriores a hoy, y la salida debe ser posterior a la entrada.
- **Cancelación:** solo se pueden cancelar reservas `ACTIVA`; una reserva cancelada no se puede facturar.
- **Validaciones de entrada:** identificación de 10 dígitos numéricos, contraseña de mínimo 6 caracteres, correo con formato válido (si se ingresa).
- **Clientes:** al reservar, si la cédula no existe se registra automáticamente el cliente.

## 5. Componentes principales

| Componente | Responsabilidad |
|---|---|
| `DBHelper` | Crea la BD SQLite y gestiona usuarios (registro, login, perfil) |
| `GestorHabitaciones` | Registrar, buscar por número/código, cambiar estado, listar disponibles |
| `GestorClientes` | Registrar y buscar por cédula o nombre completo |
| `GestorReservas` | Registrar, cancelar, detectar solapamientos, listar por cliente |
| `GestorFacturas` | Generar facturas con IVA y consultarlas |
| `PersistenciaUtil` | Serialización genérica a archivo |
| `BottomNavHelper` | Barra inferior, menú lateral y navegación |
| `DialogoUtil` | Diálogos de aviso y error con diseño propio |
| `adapter/*` | Muestran listas de habitaciones, reservas y facturas en RecyclerView |

## 6. Decisiones de diseño

- **Gestores en vez de lógica en las Activities:** así las reglas de negocio no se duplican entre pantallas.
- **`BigDecimal` para dinero:** `double` acumula errores de redondeo al calcular IVA.
- **`LocalDate`:** usa la API moderna de fechas; el `minSdk 24` la soporta con *desugaring* del compilador.
- **Validación en el constructor de `Reserva`:** un objeto inválido no puede llegar a existir.

## 7. Mejoras futuras

1. Guardar contraseñas con hash y sal (BCrypt/PBKDF2).
2. Aplicar permisos según `cargo`.
3. Unificar la persistencia en Room.
4. Generar los IDs con un contador persistente o UUID, no con el tamaño de la lista.
5. Considerar que una salida el mismo día que otra entrada no sea un solapamiento (hoy `seSolapa` es inclusivo).
6. Pruebas unitarias de la lógica de los gestores.
7. Exportar facturas a PDF y enviarlas por correo.
