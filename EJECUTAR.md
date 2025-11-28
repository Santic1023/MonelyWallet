# Guía Rápida para Ejecutar la Aplicación

## Paso 1: Crear la Base de Datos

Abre MySQL (línea de comandos, MySQL Workbench, o phpMyAdmin) y ejecuta el script `database.sql`:

**Opción A - Desde línea de comandos:**

```bash
mysql -u root -p < database.sql
```

**Opción B - Desde MySQL Workbench:**

1. Abre MySQL Workbench
2. Conéctate a tu servidor MySQL
3. File → Open SQL Script → Selecciona `database.sql`
4. Ejecuta el script (⚡ icono o F5)

**Opción C - Desde línea de comandos MySQL:**

```bash
mysql -u root -p
```

Luego copia y pega el contenido de `database.sql` y presiona Enter.

## Paso 2: Verificar/Configurar Credenciales

Si tu MySQL tiene contraseña o usa un usuario diferente, edita `src/ConexionBD.java`:

- Línea 7: Cambia `"root"` por tu usuario
- Línea 8: Cambia `""` por tu contraseña (si tienes)

## Paso 3: Descargar el Driver de MySQL

1. Ve a: https://dev.mysql.com/downloads/connector/j/
2. Descarga `mysql-connector-java-8.0.XX.jar` (Platform Independent)
3. Guárdalo en una carpeta `lib` dentro del proyecto, o en cualquier lugar accesible

**Ruta sugerida:** `C:\Users\Santi\OneDrive\Desktop\Vectores\lib\mysql-connector-java-8.0.33.jar`

## Paso 4: Compilar y Ejecutar

### Opción A: Desde IntelliJ IDEA (Recomendado)

1. Abre el proyecto en IntelliJ IDEA
2. **Agregar el driver:**
   - File → Project Structure (Ctrl+Alt+Shift+S)
   - Libraries → + → Java → Selecciona el archivo JAR de MySQL
3. **Ejecutar:**
   - Click derecho en `Main.java` → Run 'Main.main()'
   - O presiona Shift+F10

### Opción B: Desde línea de comandos

**Windows PowerShell:**

```powershell
# Navegar al directorio del proyecto
cd "C:\Users\Santi\OneDrive\Desktop\Vectores"

# Compilar (ajusta la ruta del JAR según donde lo guardaste)
javac -cp "lib\mysql-connector-java-8.0.33.jar;src" src\*.java -d out

# Ejecutar
java -cp "lib\mysql-connector-java-8.0.33.jar;out" Main
```

**Windows CMD:**

```cmd
cd C:\Users\Santi\OneDrive\Desktop\Vectores
javac -cp "lib\mysql-connector-java-8.0.33.jar;src" src\*.java -d out
java -cp "lib\mysql-connector-java-8.0.33.jar;out" Main
```

### Opción C: Desde Eclipse

1. Importa el proyecto
2. Click derecho en el proyecto → Properties → Java Build Path → Libraries
3. Add External JARs → Selecciona el driver de MySQL
4. Run → Run As → Java Application → Selecciona Main

## Paso 5: Usar la Aplicación

1. Al iniciar, verás la ventana de **Login**
2. Si no tienes cuenta, haz clic en **"Registrarse"**
3. Crea un usuario con email y contraseña
4. Inicia sesión con tus credenciales
5. Desde la ventana principal puedes:
   - Ver tu resumen financiero
   - Abrir "Gestión de Ingresos"
   - Abrir "Gestión de Gastos"

## Solución de Problemas Comunes

**Error: "No se pudo conectar a la base de datos"**

- Verifica que MySQL esté ejecutándose
- Comprueba que la base de datos `gestion_finanzas` exista
- Revisa usuario y contraseña en `ConexionBD.java`

**Error: "ClassNotFoundException: com.mysql.cj.jdbc.Driver"**

- El driver de MySQL no está en el classpath
- Asegúrate de haber agregado el JAR correctamente

**Error: "Access denied for user"**

- Tu MySQL requiere contraseña
- Actualiza `ConexionBD.java` con la contraseña correcta

## Verificar que MySQL está ejecutándose

**Windows:**

```powershell
# Verificar servicio
Get-Service -Name MySQL*

# O iniciar MySQL si no está corriendo
net start MySQL80
```

**O desde MySQL:**

```bash
mysql -u root -p
# Si conecta, MySQL está funcionando
```
