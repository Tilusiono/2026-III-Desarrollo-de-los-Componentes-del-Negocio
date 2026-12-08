
# Desarrollo de los Componentes del Negocio - 2026 III

## 📌 Repositorio del proyecto

Código fuente del proyecto:

https://github.com/Tilusiono/2026-III-Desarrollo-de-los-Componentes-del-Negocio

## 📋 Requisitos previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

- Java JDK (versión especificada en el pom.xml).
- Docker Desktop.
- MongoDB Compass.
- SQL Server Management Studio (SSMS) o DBeaver.
- Git.
- IntelliJ IDEA o Visual Studio Code (opcional).

No es necesario instalar Maven manualmente si el proyecto incluye Maven Wrapper.

## 📥 1. Clonar el repositorio

```bash
git clone https://github.com/Tilusiono/2026-III-Desarrollo-de-los-Componentes-del-Negocio.git
```

```bash
cd 2026-III-Desarrollo-de-los-Componentes-del-Negocio
```

## 🍃 2. Configuración de MongoDB

### 2.1. Crear el contenedor Docker

Ejecutar el siguiente comando en PowerShell:

```powershell
docker run -d --name mongodb --restart unless-stopped -p 27017:27017 -e MONGO_INITDB_ROOT_USERNAME=admin -e MONGO_INITDB_ROOT_PASSWORD=MongoDB2026 -v mongodb_data:/data/db mongo:8.0
```

Este comando realiza las siguientes acciones:

- Descarga la imagen de MongoDB 8.0.
- Crea e inicia el contenedor.
- Configura las credenciales del administrador.
- Habilita el puerto 27017.
- Crea un volumen para la persistencia de datos.

### 2.2. Credenciales de acceso

| Parámetro | Valor |
|---|---|
| Servidor | localhost |
| Puerto | 27017 |
| Usuario | admin |
| Contraseña | MongoDB2026 |
| Base de datos | proyecto |
| Authentication Database | admin |

### 2.3. Conexión desde MongoDB Compass

Abrir MongoDB Compass, seleccionar una nueva conexión e ingresar la siguiente URI:

```text
mongodb://admin:MongoDB2026@localhost:27017/proyecto?authSource=admin
```

Finalmente, presionar el botón **Connect**.

### 2.4. Configuración en Spring Boot

Agregar la siguiente propiedad en el archivo `application.properties` para Spring Boot 4.x:

```properties
spring.mongodb.uri=mongodb://admin:MongoDB2026@localhost:27017/proyecto?authSource=admin
```

Para Spring Boot 3.x, utilizar `spring.data.mongodb.uri`.

## 🗄️ 3. Configuración de Microsoft SQL Server

### 3.1. Crear el contenedor Docker

Ejecutar el siguiente comando en PowerShell:

```powershell
docker run -d --name sqlserver --restart unless-stopped -p 1433:1433 -e "ACCEPT_EULA=Y" -e "MSSQL_SA_PASSWORD=Admin12345@" -e "MSSQL_PID=Developer" -v sqlserver_data:/var/opt/mssql mcr.microsoft.com/mssql/server:2022-latest
```

Este comando realiza las siguientes acciones:

- Descarga la imagen de SQL Server 2022.
- Crea e inicia el contenedor.
- Configura la contraseña del usuario administrador `sa`.
- Habilita el puerto 1433.
- Utiliza la edición Developer.
- Crea un volumen para la persistencia de datos.

### 3.2. Credenciales de acceso

| Parámetro | Valor |
|---|---|
| Servidor | localhost,1433 |
| Puerto | 1433 |
| Usuario | sa |
| Contraseña | Admin12345@ |
| Autenticación | SQL Server Authentication |
| Trust Server Certificate | Activado |

### 3.3. Conexión desde SQL Server Management Studio

1. Abrir SQL Server Management Studio.
2. Ingresar `localhost,1433` en Server name.
3. Seleccionar SQL Server Authentication.
4. Ingresar el usuario `sa`.
5. Ingresar la contraseña `Admin12345@`.
6. Activar Trust Server Certificate.
7. Presionar Connect.

## 🐳 4. Administración de contenedores Docker

### Verificar contenedores activos

```powershell
docker ps
```

### Listar todos los contenedores

```powershell
docker ps -a
```

### Iniciar las bases de datos

```powershell
docker start mongodb sqlserver
```

### Detener las bases de datos

```powershell
docker stop mongodb sqlserver
```

### Reiniciar las bases de datos

```powershell
docker restart mongodb sqlserver
```

### Consultar los logs

```powershell
docker logs mongodb
```

```powershell
docker logs sqlserver
```

## 🚀 5. Ejecutar el proyecto Spring Boot

Ubicarse en el directorio del proyecto que contiene el archivo `pom.xml`.

### Verificar la versión de Java

```powershell
java -version
```

### Verificar Maven Wrapper

```powershell
.\mvnw.cmd -version
```

### Descargar dependencias y compilar

```powershell
.\mvnw.cmd clean install -DskipTests
```

### Ejecutar la aplicación

```powershell
.\mvnw.cmd spring-boot:run
```

Por defecto, la aplicación estará disponible en:

http://localhost:8080

Siempre que no se haya configurado otro puerto.

## 📊 6. Resumen de servicios

| Servicio | Host | Puerto |
|---|---|---|
| Spring Boot | localhost | 8080 |
| MongoDB 8.0 | localhost | 27017 |
| SQL Server 2022 | localhost | 1433 |

## ⚠️ 7. Consideraciones importantes

- Docker Desktop debe estar ejecutándose antes de iniciar las bases de datos.
- Los comandos de creación de contenedores se ejecutan una sola vez.
- Si los contenedores ya existen, utilizar `docker start`.
- Los volúmenes Docker permiten conservar la información de las bases de datos.
- Las contraseñas proporcionadas son exclusivamente para entornos locales de desarrollo y aprendizaje.
- No utilizar estas credenciales en ambientes de producción.
- Se recomienda restringir los puertos de las bases de datos a localhost cuando no se requiera acceso desde otros equipos.

---

**Curso:** Desarrollo de los Componentes del Negocio

**Periodo académico:** 2026-III
