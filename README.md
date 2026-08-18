# Módulo de Materiales — InventariApp (Recocraft)

Evidencia **GA7-220501096-AA2-EV01** — Codificación de módulos del software.

Módulo de codificación en **Java** con conexión **JDBC** a MySQL, que implementa las
operaciones CRUD (insertar, consultar, actualizar, eliminar) sobre la entidad
**Material** del proyecto InventariApp, dentro del esquema de base de datos ya
definido para Recocraft (empresa de bolsos, billeteras y accesorios elaborados
con materiales reciclados).

## Estructura del proyecto

```
materiales-jdbc/
├── pom.xml
├── sql/
│   └── materiales.sql            # Script de creación y datos de prueba
├── src/main/java/com/inventariapp/materiales/
│   ├── modelo/
│   │   └── Material.java         # Clase POJO
│   ├── conexion/
│   │   └── ConexionBD.java       # Conexión JDBC (singleton simple)
│   ├── dao/
│   │   ├── MaterialDAO.java      # Interfaz (contrato CRUD)
│   │   └── MaterialDAOImpl.java  # Implementación con PreparedStatement
│   └── vista/
│       └── MenuPrincipal.java    # Menú de consola para probar el CRUD
└── README.md
```

## Estándares de codificación aplicados

| Elemento   | Convención             | Ejemplo                         |
|------------|-------------------------|----------------------------------|
| Paquetes   | minúsculas, con puntos  | `com.inventariapp.materiales.dao` |
| Clases     | PascalCase              | `MaterialDAOImpl`               |
| Métodos    | camelCase, verbo inicial| `consultarPorId()`              |
| Variables  | camelCase               | `cantidadDisponible`            |
| Constantes | MAYÚSCULAS_GUION_BAJO   | `SQL_CONSULTAR_TODOS`           |

## Cómo ejecutar

1. Tener MySQL corriendo localmente y ejecutar `sql/materiales.sql`.
2. Ajustar usuario/contraseña en `ConexionBD.java`.
3. Compilar y ejecutar:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.inventariapp.materiales.vista.MenuPrincipal"
```

## Control de versiones

Este módulo sigue la misma estrategia de branching definida para InventariApp
(`main` / `develop` / `feature` / `fix`) y usa Conventional Commits.

## Pruebas realizadas

- Inserción de material de prueba (Lona de camión reciclada).
- Consulta general y por ID.
- Actualización de cantidad disponible y estado.
- Eliminación de un registro de prueba.
