# Aplicación de Gestión de Ingresos y Gastos

Aplicación Java con interfaz gráfica Swing para la gestión de ingresos y gastos personales, conectada a una base de datos MySQL.

## Características

- **Sistema de autenticación**: Login y registro de usuarios
- **Gestión de Ingresos**: Registro de ingresos con diferentes medios (Nómina, Ingresos Adicionales, Ventas)
- **Gestión de Gastos**: Registro de gastos con diferentes motivos (Alimentación, Transporte, Servicios, etc.)
- **Resumen financiero**: Visualización de totales de ingresos, gastos y balance
- **Interfaz gráfica intuitiva**: Ventanas separadas para cada funcionalidad

## Requisitos Previos

1. **Java JDK 8 o superior**
2. **MySQL Server** instalado y ejecutándose
3. **MySQL Connector/J** (driver JDBC para MySQL)

## Instalación y Configuración

### 1. Configurar MySQL

1. Asegúrate de que MySQL esté ejecutándose en tu sistema
2. Ejecuta el script `database.sql` en MySQL para crear la base de datos y las tablas:

```bash
mysql -u root -p < database.sql
```

O desde MySQL Workbench o cualquier cliente MySQL, ejecuta el contenido del archivo `database.sql`.

### 2. Configurar la Conexión

Edita el archivo `src/ConexionBD.java` y ajusta las credenciales según tu configuración de MySQL:

```java
private static final String URL = "jdbc:mysql://localhost:3306/gestion_finanzas";
private static final String USUARIO = "root";  // Cambia si es necesario
private static final String PASSWORD = "";    // Cambia si tienes contraseña
```

### 3. Agregar el Driver de MySQL

Necesitas agregar el driver JDBC de MySQL a tu proyecto:

**Opción A: Descargar manualmente**
1. Descarga `mysql-connector-java-8.0.33.jar` (o versión más reciente) desde [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
2. Agrega el archivo JAR a tu classpath o a la carpeta `lib` de tu proyecto

**Opción B: Si usas Maven o Gradle**
- Agrega la dependencia correspondiente a tu archivo de configuración

**Opción C: Si usas un IDE**
- En IntelliJ IDEA: File → Project Structure → Libraries → Add → MySQL Connector
- En Eclipse: Click derecho en el proyecto → Build Path → Add External Archives → Selecciona el JAR

### 4. Compilar y Ejecutar

**Desde línea de comandos:**
```bash
# Compilar
javac -cp ".:mysql-connector-java-8.0.33.jar" src/*.java

# Ejecutar
java -cp ".:mysql-connector-java-8.0.33.jar:src" Main
```

**Desde un IDE:**
- Asegúrate de que el driver de MySQL esté en el classpath
- Ejecuta la clase `Main.java`

## Estructura del Proyecto

```
Vectores/
├── database.sql              # Script SQL para crear la base de datos
├── src/
│   ├── Main.java             # Punto de entrada de la aplicación
│   ├── ConexionBD.java       # Clase para manejar la conexión a MySQL
│   ├── Usuario.java          # Modelo de Usuario
│   ├── Ingreso.java          # Modelo de Ingreso
│   ├── Gasto.java            # Modelo de Gasto
│   ├── UsuarioDAO.java       # Acceso a datos de usuarios
│   ├── IngresoDAO.java       # Acceso a datos de ingresos
│   ├── GastoDAO.java         # Acceso a datos de gastos
│   ├── LoginFrame.java       # Ventana de login
│   ├── RegistroFrame.java    # Ventana de registro
│   ├── MainFrame.java        # Ventana principal
│   ├── IngresosFrame.java    # Ventana de gestión de ingresos
│   └── GastosFrame.java      # Ventana de gestión de gastos
└── README.md
```

## Uso de la Aplicación

1. **Registro**: Al iniciar la aplicación, puedes crear una nueva cuenta haciendo clic en "Registrarse"
2. **Login**: Ingresa tu nombre de usuario y contraseña para acceder
3. **Gestión de Ingresos**: 
   - Selecciona el medio de ingreso (Nómina, Ingresos Adicionales, Ventas)
   - Ingresa el monto, fecha y descripción
   - Visualiza y elimina ingresos registrados
4. **Gestión de Gastos**:
   - Selecciona el motivo del gasto
   - Ingresa el monto, fecha y descripción
   - Visualiza y elimina gastos registrados
5. **Resumen**: La ventana principal muestra un resumen de tus finanzas

## Medios de Ingreso Predefinidos

- Nómina
- Ingresos Adicionales
- Ventas

## Motivos de Gasto Predefinidos

- Alimentación
- Transporte
- Servicios Públicos
- Entretenimiento
- Salud
- Educación
- Ropa
- Otros

## Notas de Seguridad

- Las contraseñas se almacenan usando hash SHA-256 (no se guardan en texto plano)
- Se recomienda cambiar las credenciales de la base de datos en producción
- Considera usar un sistema de gestión de contraseñas más robusto para aplicaciones reales

## Solución de Problemas

**Error: "No se pudo conectar a la base de datos"**
- Verifica que MySQL esté ejecutándose
- Confirma que la base de datos `gestion_finanzas` exista
- Revisa las credenciales en `ConexionBD.java`
- Asegúrate de que el driver de MySQL esté en el classpath

**Error: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"**
- El driver de MySQL no está en el classpath
- Descarga y agrega `mysql-connector-java.jar` a tu proyecto

**Error al ejecutar el script SQL**
- Verifica que tengas permisos para crear bases de datos
- Asegúrate de estar conectado como usuario con privilegios suficientes

## Licencia

Este proyecto es de código abierto y está disponible para uso educativo.

