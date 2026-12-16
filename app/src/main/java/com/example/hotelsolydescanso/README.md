# 🏨 Hotel Sol y Descanso

Aplicación móvil Android nativa para la **gestión de un hotel**: registro de personal, habitaciones, reservas y facturación. Desarrollada en **Java** con **Android Studio**.

![Java](https://img.shields.io/badge/Java-11-orange)
![Android](https://img.shields.io/badge/Android-API%2024%2B-green)
![SQLite](https://img.shields.io/badge/SQLite-local-blue)

## 📸 Capturas

| Inicio | Login | Home |
|:---:|:---:|:---:|
| ![Inicio](images/inicio.jpeg) | ![Login](images/login.jpeg) | ![Home](images/home.jpeg) |

| Reservas | Habitaciones | Facturas |
|:---:|:---:|:---:|
| ![Reservas](images/reservas.jpeg) | ![Habitaciones](images/rooms.jpeg) | ![Facturas](images/factura.jpeg) |

## ✨ Funcionalidades

- **Usuarios:** registro e inicio de sesión del personal (Recepción / Administrador) y edición de perfil.
- **Habitaciones:** registrar, listar, buscar y cambiar su estado (`DISPONIBLE`, `RESERVADA`, `OCUPADA`, `MANTENIMIENTO`).
- **Reservas:** crear (con búsqueda de habitación y de cliente), buscar y cancelar. Evita reservar una habitación en fechas que ya están ocupadas.
- **Facturación:** genera la factura de una reserva con subtotal, IVA (15 %) y total; consulta de facturas emitidas.
- **Panel de inicio:** contadores de habitaciones disponibles, ocupadas y clientes registrados.
- **Navegación:** barra inferior y menú lateral.

## 🛠️ Tecnologías

| Área | Tecnología |
|---|---|
| Lenguaje | Java 11 |
| IDE | Android Studio |
| Interfaz | XML, Material Components, RecyclerView, CardView |
| Base de datos | SQLite (`SQLiteOpenHelper`) para usuarios |
| Persistencia de datos de negocio | Serialización de objetos Java (archivos `.dat`) |
| Build | Gradle |
| SDK | `minSdk 24` · `targetSdk 37` |

## 🧱 Arquitectura

```
com.example.hotelsolydescanso
├── modelo/          Entidades y enums (Habitacion, Reserva, Factura, Cliente…)
├── gestor/          Lógica de negocio y acceso a datos (Gestor*)
├── persistencia/    Utilidad genérica de guardado/carga de objetos
├── adapter/         Adapters de RecyclerView
└── *Activity.java   Pantallas
```

Cada pantalla usa un **Gestor** en lugar de manejar los datos directamente. Así la lógica (validar solapamientos, calcular IVA, etc.) queda fuera de la interfaz y se puede cambiar sin tocar las pantallas.

Más detalle en [`docs/DOCUMENTACION.md`](docs/DOCUMENTACION.md).

## 🚀 Cómo ejecutarlo

**Requisitos:** Android Studio (versión reciente con soporte para AGP 9.x), JDK 11+ y un emulador o dispositivo con Android 7.0 (API 24) o superior.

```bash
git clone https://github.com/<tu-usuario>/hotel-sol-y-descanso.git
```

1. Abre la carpeta en Android Studio (**File → Open**).
2. Espera a que termine la sincronización de Gradle.
3. Pulsa **Run ▶** con un emulador o dispositivo conectado.

**Primer uso:** como la base de datos empieza vacía, entra a **Registrarse** para crear un usuario (identificación de 10 dígitos y contraseña de mínimo 6 caracteres) y luego inicia sesión. Después registra habitaciones desde la sección **Habitaciones**.

## ⚠️ Limitaciones conocidas

Es un proyecto académico y estas son las mejoras pendientes:

- Las contraseñas se guardan en texto plano; lo correcto es guardar un hash con sal.
- El campo `cargo` (Recepción / Administrador) se guarda, pero todavía no restringe funciones por rol.
- Los datos de negocio usan serialización `.dat`; migrarlos a SQLite (o Room) daría consultas, integridad y migraciones.
- El campo de capacidad al registrar una habitación se valida pero no se guarda.
- Los IDs de reserva y factura se generan según el tamaño de la lista.

## 🗺️ Próximos pasos

- [ ] Hash de contraseñas
- [ ] Control de acceso por rol
- [ ] Migrar entidades a Room/SQLite
- [ ] Pruebas unitarias de `GestorReservas` y `GestorFacturas`
- [ ] Exportar facturas a PDF

## 👤 Autor

**<Isaías Cabanilla>**
[GitHub](https://github.com/IsaCab7000/)
    