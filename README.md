# Gestor de datos · Agenda de contactos (Android + SQLite)

Aplicación Android para gestionar una agenda de contactos guardada en una base de datos local **SQLite**.
Proyecto realizado durante el CFGS de Desarrollo de Aplicaciones Multiplataforma (DAM).

<!-- Añade aquí una o dos capturas de la app:
![Pantalla principal](docs/captura-principal.png)
-->

## Funcionalidades

- **Alta** de contactos (ID, nombre, apellidos, correo y teléfono), con validación de campos vacíos.
- **Búsqueda por ID** y carga del contacto en el formulario.
- **Modificación** y **eliminación** de contactos por ID.
- **Búsqueda avanzada por apellidos** (coincidencia parcial con `LIKE`), ordenada por nombre, con botones
  **anterior / siguiente** para recorrer los resultados.
- Mensajes al usuario para cada operación (guardado, no encontrado, ID repetido, primer/último registro…).

## Tecnologías

- Java
- Android Studio (Gradle, Kotlin DSL)
- SQLite (`SQLiteOpenHelper`, `ContentValues`, `Cursor`)

## Estructura

```
app/src/main/java/apfel/mathias/gestor_datos/
├── MainActivity.java    # Interfaz y operaciones CRUD
├── BBDD_Helper.java     # Creación y actualización de la base de datos
└── Estruct_BBDD.java    # Nombre de la tabla, columnas y sentencias SQL
```

## Modelo de datos

Tabla `CONTACTS`:

| Columna   | Tipo    | Descripción          |
|-----------|---------|----------------------|
| `Id`      | INTEGER | Clave primaria       |
| `Nom`     | TEXT    | Nombre               |
| `Cognoms` | TEXT    | Apellidos            |
| `email`   | TEXT    | Correo electrónico   |
| `telefon` | TEXT    | Teléfono             |

## Cómo ejecutarlo

1. Clona el repositorio:
   ```bash
   git clone https://github.com/mgapfel/Gestor_datos.git
   ```
2. Ábrelo con **Android Studio** y espera a que Gradle sincronice.
3. Ejecuta la app en un emulador o en un dispositivo Android.

## Autor

**Mathias Gabriel Apfel** · [GitHub](https://github.com/mgapfel) · [LinkedIn](https://www.linkedin.com/in/mathias-apfel-1b9853333)
