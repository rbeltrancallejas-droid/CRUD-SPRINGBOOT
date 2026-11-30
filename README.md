# CRUD Spring Boot

API REST desarrollada con Spring Boot, Spring Security, Spring Data JPA y PostgreSQL. El proyecto administra usuarios, clientes y clientes finales (customers), con autenticacion HTTP Basic y autorizacion por roles.

## Tecnologias

- Java 21
- Spring Boot 4.1.2
- Spring Web
- Spring Data JPA / Hibernate
- Spring Security
- PostgreSQL
- Lombok
- Maven

## Requisitos previos

- JDK 21
- Maven 3.9 o superior, o el Maven Wrapper incluido
- PostgreSQL 12 o superior
- Postman

## Base de datos

La aplicacion esta configurada para conectarse a PostgreSQL mediante variables de entorno:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5433/crud_springboot}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:}
```

Crea la base de datos antes de iniciar el proyecto:

```sql
CREATE DATABASE crud_springboot;
```

Antes de iniciar la API, define las variables de entorno en PowerShell:

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5433/crud_springboot"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "tu_contrasena"
```

No debes escribir contrasenas reales ni credenciales privadas dentro de `application.properties`.

Hibernate crea o actualiza automaticamente las tablas mediante `spring.jpa.hibernate.ddl-auto=update`.

Si tu PostgreSQL usa otro puerto, URL, usuario o contrasena, ajusta las variables de entorno `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` sin modificar [`application.properties`](src/main/resources/application.properties).

## Ejecucion

Desde la raiz del proyecto:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### Linux/macOS

```bash
./mvnw spring-boot:run
```

Tambien puede generarse y ejecutarse el JAR:

```powershell
.\mvnw.cmd clean package
java -jar target\crudsprinboot-0.0.1-SNAPSHOT.jar
```

La API queda disponible, por defecto, en:

```text
http://localhost:8080
```

## Seguridad

Todos los endpoints estan protegidos, excepto el registro de usuarios:

```text
POST /api/v0/users/register
```

La API usa autenticacion HTTP Basic. En Postman selecciona:

1. `Authorization`
2. Tipo `Basic Auth`
3. Ingresa el usuario y la contrasena registrados

Los roles disponibles son:

| Rol | Permisos |
|---|---|
| `USER` | Consultar clientes y customers |
| `ADMIN` | Consultar, crear y eliminar recursos; consultar usuarios |

Spring convierte internamente el valor del enum a la autoridad `ROLE_ADMIN` o `ROLE_USER`.

## Modelos

### AppUser

```json
{
  "id": 1,
  "username": "admin",
  "password": "123456",
  "role": "ADMIN"
}
```

Roles permitidos:

- `ADMIN`
- `USER`

La contrasena se almacena cifrada con BCrypt. El campo de la respuesta puede contener el dato cifrado al consultar usuarios; no se debe usar como contrasena original para iniciar sesion.

### Client

```json
{
  "id": 1,
  "name": "Cliente Ejemplo",
  "email": "cliente@ejemplo.com",
  "phone": "3312345678"
}
```

### Customer

```json
{
  "id": 1,
  "name": "Consumidor Ejemplo",
  "email": "consumidor@ejemplo.com",
  "phone": "3398765432"
}
```

El campo `id` no es necesario al crear un registro.

## Endpoints

Base URL:

```text
http://localhost:8080
```

| Metodo | Endpoint | Acceso | Descripcion |
|---|---|---|---|
| `POST` | `/api/v0/users/register` | Publico | Registra un usuario |
| `GET` | `/api/v0/users/all` | `ADMIN` | Lista todos los usuarios |
| `GET` | `/api/v0/clients/all` | `ADMIN`, `USER` | Lista todos los clientes |
| `GET` | `/api/v0/clients/{id}` | `ADMIN`, `USER` | Busca un cliente por ID |
| `POST` | `/api/v0/clients/create` | `ADMIN` | Crea un cliente |
| `DELETE` | `/api/v0/clients/{id}` | `ADMIN` | Elimina un cliente |
| `GET` | `/api/v0/customers/all` | `ADMIN`, `USER` | Lista todos los customers |
| `GET` | `/api/v0/customers/{id}` | `ADMIN`, `USER` | Busca un customer por ID |
| `POST` | `/api/v0/customers/create` | `ADMIN` | Crea un customer |
| `DELETE` | `/api/v0/customers/{id}` | `ADMIN` | Elimina un customer |

## Uso en Postman

### 1. Registrar un usuario administrador

**Metodo:** `POST`

**URL:**

```text
http://localhost:8080/api/v0/users/register
```

**Authorization:** `No Auth`

**Headers:**

```text
Content-Type: application/json
```

**Body:** selecciona `raw` y `JSON`

```json
{
  "username": "admin",
  "password": "123456",
  "role": "ADMIN"
}
```

**Respuesta esperada:**

- Estado: `200 OK`
- Se devuelve el usuario creado. La contrasena aparece cifrada en el campo `password`.

### 2. Registrar un usuario normal

**Metodo:** `POST`

**URL:**

```text
http://localhost:8080/api/v0/users/register
```

**Authorization:** `No Auth`

**Body:**

```json
{
  "username": "usuario",
  "password": "123456",
  "role": "USER"
}
```

### 3. Configurar autenticacion HTTP Basic

En cada endpoint protegido:

1. Abre la pestaña `Authorization`.
2. Selecciona `Basic Auth`.
3. Ingresa las credenciales creadas durante el registro.

Ejemplo para el usuario administrador:

```text
Username: admin
Password: 123456
```

### 4. Consultar todos los usuarios

Solo disponible para `ADMIN`.

**Metodo:** `GET`

**URL:**

```text
http://localhost:8080/api/v0/users/all
```

**Authorization:** `Basic Auth`

**Respuesta esperada:** `200 OK` con una lista de usuarios.

### 5. Crear un cliente

Solo disponible para `ADMIN`.

**Metodo:** `POST`

**URL:**

```text
http://localhost:8080/api/v0/clients/create
```

**Authorization:** `Basic Auth`

**Headers:**

```text
Content-Type: application/json
```

**Body:**

```json
{
  "name": "Cliente Ejemplo",
  "email": "cliente@ejemplo.com",
  "phone": "3312345678"
}
```

**Respuesta esperada:** `200 OK`

### 6. Obtener todos los clientes

Disponible para `ADMIN` y `USER`.

**Metodo:** `GET`

**URL:**

```text
http://localhost:8080/api/v0/clients/all
```

**Authorization:** `Basic Auth`

**Respuesta esperada:** `200 OK` con una lista de clientes.

### 7. Obtener un cliente por ID

Disponible para `ADMIN` y `USER`.

**Metodo:** `GET`

**URL:**

```text
http://localhost:8080/api/v0/clients/1
```

**Authorization:** `Basic Auth`

Si el ID no existe, este endpoint puede devolver `null` con estado `200 OK`.

### 8. Eliminar un cliente

Solo disponible para `ADMIN`.

**Metodo:** `DELETE`

**URL:**

```text
http://localhost:8080/api/v0/clients/1
```

**Authorization:** `Basic Auth`

**Respuesta esperada:** `200 OK`

### 9. Crear un customer

Solo disponible para `ADMIN`.

**Metodo:** `POST`

**URL:**

```text
http://localhost:8080/api/v0/customers/create
```

**Authorization:** `Basic Auth`

**Headers:**

```text
Content-Type: application/json
```

**Body:**

```json
{
  "name": "Consumidor Ejemplo",
  "email": "consumidor@ejemplo.com",
  "phone": "3398765432"
}
```

**Respuesta esperada:** `201 Created`

### 10. Obtener todos los customers

Disponible para `ADMIN` y `USER`.

**Metodo:** `GET`

**URL:**

```text
http://localhost:8080/api/v0/customers/all
```

**Authorization:** `Basic Auth`

**Respuesta esperada:** `200 OK` con una lista de customers.

### 11. Obtener un customer por ID

Disponible para `ADMIN` y `USER`.

**Metodo:** `GET`

**URL:**

```text
http://localhost:8080/api/v0/customers/1
```

**Authorization:** `Basic Auth`

**Respuestas:**

- `200 OK`: customer encontrado
- `404 Not Found`: customer inexistente

### 12. Eliminar un customer

Solo disponible para `ADMIN`.

**Metodo:** `DELETE`

**URL:**

```text
http://localhost:8080/api/v0/customers/1
```

**Authorization:** `Basic Auth`

**Respuesta esperada:** `204 No Content`

## Códigos de estado HTTP

| Estado | Significado |
|---|---|
| `200 OK` | Solicitud procesada correctamente |
| `201 Created` | Recurso creado correctamente |
| `204 No Content` | Recurso eliminado correctamente |
| `401 Unauthorized` | No se envio autenticacion o las credenciales son invalidas |
| `403 Forbidden` | El usuario autenticado no tiene el rol requerido |
| `404 Not Found` | El customer solicitado no existe |

## Ejemplos con curl

Registrar un administrador:

```bash
curl -X POST "http://localhost:8080/api/v0/users/register" ^
  -H "Content-Type: application/json" ^
  -d "{\"username\":\"admin\",\"password\":\"123456\",\"role\":\"ADMIN\"}"
```

En PowerShell, una forma segura de ejecutar el mismo registro es:

```powershell
$body = @{
  username = "admin"
  password = "123456"
  role = "ADMIN"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/v0/users/register" `
  -Method Post -ContentType "application/json" -Body $body
```

Consultar clientes con HTTP Basic:

```powershell
$cred = [Convert]::ToBase64String([Text.Encoding]::ASCII.GetBytes("admin:123456"))
Invoke-RestMethod -Uri "http://localhost:8080/api/v0/clients/all" `
  -Headers @{ Authorization = "Basic $cred" }
```

Crear un cliente:

```powershell
$body = @{
  name = "Cliente Ejemplo"
  email = "cliente@ejemplo.com"
  phone = "3312345678"
} | ConvertTo-Json

$cred = [Convert]::ToBase64String([Text.Encoding]::ASCII.GetBytes("admin:123456"))
Invoke-RestMethod -Uri "http://localhost:8080/api/v0/clients/create" `
  -Method Post -ContentType "application/json" -Body $body `
  -Headers @{ Authorization = "Basic $cred" }
```

Eliminar un customer:

```powershell
$cred = [Convert]::ToBase64String([Text.Encoding]::ASCII.GetBytes("admin:123456"))
Invoke-RestMethod -Uri "http://localhost:8080/api/v0/customers/1" `
  -Method Delete -Headers @{ Authorization = "Basic $cred" }
```

## Pruebas

Ejecuta las pruebas del proyecto:

```powershell
.\mvnw.cmd test
```

La prueba disponible valida que el contexto de Spring Boot pueda iniciarse correctamente.

## Importar una colección a Postman

Puedes crear una colección manualmente con los ejemplos anteriores. En Postman:

1. Haz clic en `Import`.
2. Selecciona `Raw text` o pega el contenido de una colección exportada.
3. Configura una variable de entorno:

```text
baseUrl = http://localhost:8080
```

4. Usa las rutas relativas `/api/v0/...` a partir de `baseUrl`.
5. Crea un entorno llamado `CRUD Spring Boot`.
6. Configura `username` y `password` y habilita `Basic Auth`.

## Estructura del proyecto

```text
src/
  main/
    java/edu/tecmm/erm/crudsprinboot/
      CrudsprinbootApplication.java
      controller/
        AppUserController.java
        ClientController.java
        CustomerController.java
      model/
        AppUser.java
        Client.java
        Customer.java
        Role.java
      repository/
        AppUserRepository.java
        ClientRepository.java
        CustomerRepository.java
      security/
        SecurityConfig.java
      services/
        AppUserService.java
        ClientService.java
        ClientServiceImpl.java
        CustomerService.java
        CustomerServiceImpl.java
  main/resources/
    application.properties
  test/
    java/edu/tecmm/erm/crudsprinboot/
      CrudsprinbootApplicationTests.java
```

## Alcance actual

La implementación cuenta actualmente con operaciones de consulta, creación y eliminación para clientes y customers. Los servicios incluyen metodos `updateClient` y `updateCustomer`, pero no hay endpoints HTTP `PUT` o `PATCH` asociados en los controladores.