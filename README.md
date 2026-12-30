# PROYECTO ERICK MILLARES

# Gestión de Estudiantes - API REST con Quarkus

API REST para la gestión de estudiantes (CRUD) desarrollada con Quarkus, Hibernate ORM con Panache y MySQL (Dev Services).

- **Puerto:** `9092`
- **Ruta base:** `/estudiante`
- **Ejecución en desarrollo:** `.\mvnw quarkus:dev`

---

## Endpoints CRUD y comandos `curl`

> **Nota para Windows PowerShell:** usar `curl.exe` (no `curl`, que es alias de `Invoke-WebRequest`) y el operador `--%` cuando se envíe JSON para evitar problemas de escape de comillas.
>
> **Nota para Bash / CMD / Linux / macOS:** usar `curl` normal y sustituir `--%` por nada, manteniendo las comillas dobles con `\"` (en Bash se puede usar comillas simples exteriores).

### 1. Crear estudiante (POST)

- **Método:** `POST`
- **Endpoint:** `/estudiante`
- **Respuesta esperada:** `201 Created` + cabecera `Location`

**PowerShell:**
```powershell
curl.exe --% -i -X POST "http://localhost:9092/estudiante" -H "Content-Type: application/json" -d "{\"nombres\":\"Pepe\",\"apellidos\":\"Perales\",\"ci\":\"12345678\",\"correo\":\"pepe.perales@gmail.com\",\"carrera\":\"Ingenieria de Sistemas\",\"semestre\":3}"
```
```bash
curl -i -X POST "http://localhost:9092/estudiante" \
-H "Content-Type: application/json" \
-d '{"nombres":"Pepe","apellidos":"Perales","ci":"12345678","correo":"pepe.perales@gmail.com","carrera":"Ingenieria de Sistemas","semestre":3}'
```

### 2. MOSTRAR ESTUDIANTES (GET)

- **Método:** `GET`
- **Endpoint:** `/estudiante`
- **Respuesta esperada:** `200 OK`

**PowerShell:**
```powershell
curl -i "http://localhost:9092/estudiante"
```

### 3. MOSTRAR ESTUDIANTES POR ID (GET)

- **Método:** `GET`
- **Endpoint:** `/estudiante/{id}`
- **Respuesta esperada:** `200 OK` o `404 Not Found`

**PowerShell:**
```powershell
curl -i "http://localhost:9092/estudiante/3"
```

### 4. ACTUALIZAR ESTUDIANTE (PUT)

- **Método:** `PUT`
- **Endpoint:** `/estudiante/{id}`
- **Respuesta esperada:** `200 OK` o `204 No Content` y `404 No Content` si no existe 

**PowerShell:**
```powershell
curl -i -X PUT "http://localhost:9092/estudiante/3" \
  -H "Content-Type: application/json" \
  -d '{"nombres":"Sergio","apellidos":"Maydana","ci":"987654CBBA","correo":"correo.prueba@gmail.com","carrera":"Ingenieria de Sistemas","semestre":5}'
```


### 5. ELIMINAR ESTUDIANTE (DELETE)

- **Método:** `DELETE`
- **Endpoint:** `/estudiante/{id}`
- **Respuesta esperada:** `200 OK` y `404 No Content` si no existe

**PowerShell:**
```powershell
curl -i -X DELETE "http://localhost:9092/estudiante/3"
```
