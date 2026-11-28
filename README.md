# 🏥 Sistema Médico – Backend (Grupo 01)

Backend del sistema médico desarrollado como proyecto académico con una arquitectura cliente-servidor.

* **Backend:** Java + Spring Boot (entregado terminado por el docente)
* **Frontend:** Angular (lo desarrolla cada alumno)
* **Base de datos:** MySQL
* **Pruebas de API:** Postman

## 📋 Descripción

El docente entrega el backend terminado (API REST). Cada alumno desarrolla en **Angular** el módulo de **una tabla** (listar, registrar, editar y eliminar), consumiendo los endpoints de este documento y cargando los combos (selectores) de los campos foráneos con los endpoints de `/api/util`.

Los endpoints de estas tablas **no usan token**: no hace falta hacer login ni enviar el header `Authorization`.

## 🛠️ Tecnologías utilizadas

### Backend

* Java 25
* Spring Boot 4.1.1
* Spring Data JPA
* Spring Security (los endpoints de este documento están abiertos con `permitAll`)
* Maven (incluye `mvnw`)
* MySQL

### Frontend (a cargo de los alumnos)

* Angular
* TypeScript
* HTML5 y CSS3

### Herramientas

* Postman
* Git

## ▶️ Ejecución del backend

1. Crear la base de datos ejecutando el script `SQL_Grupo01_Sistema_Medico.sql` en MySQL. Crea la base `grupo01_sistema_medico` con datos de ejemplo.
2. Revisar `src/main/resources/application.properties` y ajustar el usuario y la contraseña de MySQL a tu máquina (por defecto `root` / `mysql`).
3. Levantar el backend:

```bash
./mvnw spring-boot:run
```

En Windows: `mvnw.cmd spring-boot:run`.

El servidor estará disponible en:

```
http://localhost:8091
```

El backend acepta peticiones del frontend solo desde `http://localhost:4200` (CORS). Levanta Angular con `ng serve` en ese puerto.

## 👥 Asignación de tablas

| N° | Código | Alumno | Tabla asignada | Ruta base |
| -- | ------ | ------ | -------------- | --------- |
| 1 | N02004876 | Martinez Vivanco Vasco Adriano | `AtencionMedica` | `/api/atencionMedica` |
| 2 | N04432283 | Cordero Casavilca Cielo Yessenia | `CitaMedica` | `/api/citaMedica` |
| 3 | N04432376 | Bravo Ochante Marycielo Helen | `EspecialidadMedica` | `/api/especialidadMedica` |
| 4 | N04432061 | Trinidad Mautino Leonel Sebastian | `HistoriaClinica` | `/api/historiaClinica` |
| 5 | N03787462 | Alva Camino Max | `HorarioMedico` | `/api/horarioMedico` |

Cada alumno trabaja **solo su tabla**, pero puede ver el resto de secciones para entender cómo se relacionan.

## 📌 Reglas generales para consumir la API

**URL base:** `http://localhost:8091`

### Operaciones de cada tabla

Las cinco tablas tienen exactamente los mismos endpoints. Reemplaza `{ruta}` por la ruta base de tu tabla.

| Operación | Método | Endpoint | Cuerpo | Respuesta |
| --------- | ------ | -------- | ------ | --------- |
| Listar | `GET` | `/api/{ruta}` | — | `200` y lista de registros |
| Obtener por id | `GET` | `/api/{ruta}/{id}` | — | `200` y el registro, o `404` si no existe |
| **Registrar** | `POST` | `/api/{ruta}` | JSON **sin** el id | `201` y el registro creado (con su id) |
| Actualizar | `PUT` | `/api/{ruta}` | JSON **con** el id | `200` y el registro actualizado |
| Eliminar | `DELETE` | `/api/{ruta}/{id}` | — | `204` sin contenido |

### Cómo enviar los campos foráneos

Los campos foráneos se envían como **objeto con solo su id**, no como número suelto:

```json
"doctor": { "idUsuario": 2 },
"tipoCita": { "idDataCatalogo": 4 }
```

* Si la clave foránea apunta a un **usuario** (paciente o doctor), el id se llama `idUsuario`.
* Si apunta a un **catálogo** (tipo, estado, grupo sanguíneo, día, etc.), el id se llama `idDataCatalogo`.
* Si apunta a una **cita**, el id se llama `idCita`.

### Formatos de datos

| Tipo | Formato | Ejemplo |
| ---- | ------- | ------- |
| Fecha | `yyyy-MM-dd` | `"2026-12-01"` |
| Hora | `HH:mm:ss` | `"09:00:00"` |
| Decimal | número JSON con punto | `68.50` |
| Estado | texto; `"1"` = activo | `"1"` |

### Puntos importantes

* En el **PUT** el id debe ir dentro del JSON. Si lo omites, el backend crea un registro nuevo en lugar de actualizar.
* En el **POST** no envíes el id: lo genera la base de datos.
* Siempre envía el header `Content-Type: application/json` en `POST` y `PUT`.
* Si un campo obligatorio de la base de datos (`NOT NULL`) llega vacío, el backend responde con error `500`.

## 🔗 Endpoints para cargar los combos (campos foráneos)

Todos son `GET`, no necesitan token y se cargan **al abrir el formulario**.

| Endpoint | Qué devuelve | Valor del combo | Texto a mostrar |
| -------- | ------------ | --------------- | --------------- |
| `/api/util/listaDoctores` | Usuarios con rol Doctor | `idUsuario` | `nombreCompleto` |
| `/api/util/listaPacientes` | Usuarios con rol Paciente | `idUsuario` | `nombreCompleto` |
| `/api/util/listaCitas` | Citas médicas | `idCita` | `fechaCita`, `horaCita` y `paciente.nombreCompleto` |
| `/api/util/listaTipoDeCita` | Catálogo: tipos de cita | `idDataCatalogo` | `descripcion` |
| `/api/util/listaEstadoDeCita` | Catálogo: estados de cita | `idDataCatalogo` | `descripcion` |
| `/api/util/listaTipoDeDiagnostico` | Catálogo: tipos de diagnóstico | `idDataCatalogo` | `descripcion` |
| `/api/util/listaEspecialidadMedica` | Catálogo: especialidades médicas | `idDataCatalogo` | `descripcion` |
| `/api/util/listaGrupoSanguineo` | Catálogo: grupos sanguíneos | `idDataCatalogo` | `descripcion` |
| `/api/util/listaDiaDeLaSemana` | Catálogo: días (Lunes a Domingo) | `idDataCatalogo` | `descripcion` |

Ejemplo de respuesta de un combo de catálogo (`/api/util/listaTipoDeCita`):

```json
[
  { "idDataCatalogo": 4, "descripcion": "Presencial", "estado": "1", "catalogo": { "idCatalogo": 2, "descripcion": "Tipos de Cita", "estado": "1" } },
  { "idDataCatalogo": 5, "descripcion": "Virtual / Telemedicina", "estado": "1", "catalogo": { "idCatalogo": 2, "descripcion": "Tipos de Cita", "estado": "1" } }
]
```

Ejemplo de respuesta de un combo de usuarios (`/api/util/listaDoctores`):

```json
[
  { "idUsuario": 2, "nombreCompleto": "Carlos Eduardo Mendoza Paredes", "dni": "45896321", "correo": "cmendoza@clinica.com" }
]
```

### Ejemplo en Angular

```typescript
// util.service.ts
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class UtilService {
  private api = 'http://localhost:8091/api/util';
  constructor(private http: HttpClient) {}

  listaDoctores()  { return this.http.get<any[]>(`${this.api}/listaDoctores`); }
  listaTipoDeCita() { return this.http.get<any[]>(`${this.api}/listaTipoDeCita`); }
}
```

```html
<!-- el valor del combo es el objeto con su id -->
<select [(ngModel)]="cita.doctor" name="doctor">
  <option *ngFor="let d of doctores" [ngValue]="{ idUsuario: d.idUsuario }">{{ d.nombreCompleto }}</option>
</select>
```

---

## 1️⃣ Alumno 1 – `AtencionMedica`

**Alumno:** Martinez Vivanco Vasco Adriano (N02004876)
**Ruta base:** `/api/atencionMedica`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idAtencion` | número | — | Lo genera la base de datos |
| `citaMedica` | objeto | ✅ | Clave foránea a la cita |
| `tipoDiagnostico` | objeto | ✅ | Clave foránea a catálogo |
| `sintomas` | texto | No | |
| `diagnostico` | texto | No | |
| `tratamiento` | texto | No | |
| `peso` | decimal | No | Máximo `999.99` |
| `presionArterial` | texto | No | Hasta 20 caracteres, por ejemplo `"120/80"` |
| `temperatura` | decimal | No | Máximo `99.99` |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `citaMedica` | `GET /api/util/listaCitas` | `idCita` | fecha, hora y paciente |
| `tipoDiagnostico` | `GET /api/util/listaTipoDeDiagnostico` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/atencionMedica`

```json
{
  "citaMedica": { "idCita": 1 },
  "tipoDiagnostico": { "idDataCatalogo": 10 },
  "sintomas": "Dolor de cabeza y fatiga.",
  "diagnostico": "Cefalea tensional.",
  "tratamiento": "Reposo e hidratación.",
  "peso": 70.50,
  "presionArterial": "120/80",
  "temperatura": 36.50,
  "estado": "1"
}
```

### Actualizar – `PUT /api/atencionMedica`

Mismo JSON, agregando `"idAtencion": 1` como primer campo.

---

## 2️⃣ Alumno 2 – `CitaMedica`

**Alumno:** Cordero Casavilca Cielo Yessenia (N04432283)
**Ruta base:** `/api/citaMedica`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idCita` | número | — | Lo genera la base de datos |
| `paciente` | objeto | ✅ | Clave foránea a usuario |
| `doctor` | objeto | ✅ | Clave foránea a usuario |
| `tipoCita` | objeto | ✅ | Clave foránea a catálogo |
| `estadoCita` | objeto | ✅ | Clave foránea a catálogo |
| `fechaCita` | fecha | ✅ | `yyyy-MM-dd` |
| `horaCita` | hora | ✅ | `HH:mm:ss` |
| `motivoConsulta` | texto | No | |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `paciente` | `GET /api/util/listaPacientes` | `idUsuario` | `nombreCompleto` |
| `doctor` | `GET /api/util/listaDoctores` | `idUsuario` | `nombreCompleto` |
| `tipoCita` | `GET /api/util/listaTipoDeCita` | `idDataCatalogo` | `descripcion` |
| `estadoCita` | `GET /api/util/listaEstadoDeCita` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/citaMedica`

```json
{
  "paciente": { "idUsuario": 3 },
  "doctor": { "idUsuario": 2 },
  "tipoCita": { "idDataCatalogo": 4 },
  "estadoCita": { "idDataCatalogo": 6 },
  "fechaCita": "2026-12-01",
  "horaCita": "09:00:00",
  "motivoConsulta": "Control general.",
  "estado": "1"
}
```

### Actualizar – `PUT /api/citaMedica`

Mismo JSON, agregando `"idCita": 1` como primer campo.

---

## 3️⃣ Alumno 3 – `EspecialidadMedica`

**Alumno:** Bravo Ochante Marycielo Helen (N04432376)
**Ruta base:** `/api/especialidadMedica`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idEspecialidad` | número | — | Lo genera la base de datos |
| `doctor` | objeto | ✅ | Clave foránea a usuario |
| `especialidadTipo` | objeto | ✅ | Clave foránea a catálogo |
| `colegiatura` | texto | No | Hasta 45 caracteres, por ejemplo `"CMP-58492"` |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `doctor` | `GET /api/util/listaDoctores` | `idUsuario` | `nombreCompleto` |
| `especialidadTipo` | `GET /api/util/listaEspecialidadMedica` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/especialidadMedica`

```json
{
  "doctor": { "idUsuario": 2 },
  "especialidadTipo": { "idDataCatalogo": 1 },
  "colegiatura": "CMP-58492",
  "estado": "1"
}
```

### Actualizar – `PUT /api/especialidadMedica`

Mismo JSON, agregando `"idEspecialidad": 1` como primer campo.

---

## 4️⃣ Alumno 4 – `HistoriaClinica`

**Alumno:** Trinidad Mautino Leonel Sebastian (N04432061)
**Ruta base:** `/api/historiaClinica`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idHistoriaClinica` | número | — | Lo genera la base de datos |
| `paciente` | objeto | ✅ | Clave foránea a usuario |
| `numeroHistoria` | texto | ✅ | **Único**. Hasta 20 caracteres, por ejemplo `"HC-2026-0003"` |
| `grupoSanguineo` | objeto | ✅ | Clave foránea a catálogo |
| `alergias` | texto | No | |
| `antecedentes` | texto | No | |
| `estado` | texto | No | `"1"` = activo |

> ⚠️ `numeroHistoria` no se puede repetir. Si registras uno que ya existe, el backend responde con error.

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `paciente` | `GET /api/util/listaPacientes` | `idUsuario` | `nombreCompleto` |
| `grupoSanguineo` | `GET /api/util/listaGrupoSanguineo` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/historiaClinica`

```json
{
  "paciente": { "idUsuario": 3 },
  "numeroHistoria": "HC-2026-0003",
  "grupoSanguineo": { "idDataCatalogo": 23 },
  "alergias": "Ninguna conocida.",
  "antecedentes": "Sin antecedentes relevantes.",
  "estado": "1"
}
```

### Actualizar – `PUT /api/historiaClinica`

Mismo JSON, agregando `"idHistoriaClinica": 1` como primer campo.

---

## 5️⃣ Alumno 5 – `HorarioMedico`

**Alumno:** Alva Camino Max (N03787462)
**Ruta base:** `/api/horarioMedico`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idHorario` | número | — | Lo genera la base de datos |
| `doctor` | objeto | ✅ | Clave foránea a usuario |
| `diaSemana` | objeto | ✅ | Clave foránea a catálogo |
| `horaInicio` | hora | ✅ | `HH:mm:ss` |
| `horaFin` | hora | ✅ | `HH:mm:ss` |
| `consultorio` | texto | No | Hasta 45 caracteres |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `doctor` | `GET /api/util/listaDoctores` | `idUsuario` | `nombreCompleto` |
| `diaSemana` | `GET /api/util/listaDiaDeLaSemana` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/horarioMedico`

```json
{
  "doctor": { "idUsuario": 2 },
  "diaSemana": { "idDataCatalogo": 25 },
  "horaInicio": "08:00:00",
  "horaFin": "13:00:00",
  "consultorio": "Consultorio 201",
  "estado": "1"
}
```

### Actualizar – `PUT /api/horarioMedico`

Mismo JSON, agregando `"idHorario": 1` como primer campo.

---

## 🧪 Pruebas con Postman

El proyecto incluye la colección **`Grupo01_Sistema_Medico.postman_collection.json`**.

1. En Postman: **Import** y selecciona el archivo.
2. La colección ya trae la variable `baseUrl` con el valor `http://localhost:8091`. Cámbiala si tu backend usa otro puerto.
3. Con el backend levantado, abre la carpeta de **tu alumno**. Cada carpeta contiene, en este orden:
   * **Combos:** los `GET` de `/api/util` que llenan tus selectores. Guardan automáticamente el primer id de cada lista para usarlo en los siguientes pasos.
   * **1. Registrar** (`POST`): crea un registro y guarda su id.
   * **2. Listar** (`GET`).
   * **3. Obtener por id** (`GET`).
   * **4. Actualizar** (`PUT`).
   * **5. Eliminar** (`DELETE`): borra el registro creado en el paso 1, así la base queda como estaba.
4. Para correr toda una carpeta de una vez: clic derecho sobre ella, **Run folder**.

Cada petición incluye pruebas automáticas (pestaña **Tests**) que verifican el código de respuesta esperado (`200`, `201` o `204`).

### 📎 IDs de referencia (datos de ejemplo del script)

| Dato | Ids |
| ---- | --- |
| Doctor | `2` (Carlos Eduardo Mendoza Paredes) |
| Paciente | `3` (Maria Fernanda Torres Vega) |
| Tipo de cita | `4` Presencial, `5` Virtual / Telemedicina |
| Estado de cita | `6` Programada, `7` Atendida, `8` Cancelada |
| Tipo de diagnóstico | `9` Presuntivo, `10` Definitivo |
| Especialidad | `1` Cardiología, `2` Pediatría, `3` Medicina General |
| Grupo sanguíneo | `17` A+, `18` A-, `19` B+, `20` B-, `21` AB+, `22` AB-, `23` O+, `24` O- |
| Día de la semana | `25` Lunes, `26` Martes, `27` Miércoles, `28` Jueves, `29` Viernes, `30` Sábado, `31` Domingo |

Estos ids sirven para probar rápido, pero en Angular **siempre carga los combos desde `/api/util`**; no escribas ids fijos en el código.

## ❗ Errores comunes

| Síntoma | Causa probable |
| ------- | -------------- |
| `401` | Estás llamando a una ruta que no es de este documento, o con la ruta mal escrita. |
| Error de CORS en el navegador | Angular no está corriendo en `http://localhost:4200`. |
| `500` al registrar | Falta un campo obligatorio, o enviaste un campo foráneo como número suelto en vez de objeto `{ "idXxx": n }`. |
| El PUT crea un registro nuevo | Falta el id dentro del JSON. |
| `500` al registrar `HistoriaClinica` | El `numeroHistoria` ya existe. |
| `404` al obtener por id | El registro no existe. |

## 📄 Licencia

Proyecto desarrollado con fines académicos.

---

## Deploy en Render (PostgreSQL)

El proyecto usa PostgreSQL y lee la configuración desde variables de entorno.

1. Crea una base de datos PostgreSQL en Render y vincúlala al servicio web (Render inyecta `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER` y `PGPASSWORD`).
2. Ejecuta `SQL_Grupo01_Sistema_Medico_postgres.sql` en esa base de datos (crea las 14 tablas, carga los datos y ajusta las secuencias).
3. Configura el servicio web con:
   - **Runtime:** Java 25 (Maven)
   - **Build:** `mvn clean package -DskipTests`
   - **Start:** `java -jar target/upc-examen-grupo-01-0.0.1-SNAPSHOT.jar`
4. Variables de entorno opcionales:
   - `JPA_DDL_AUTO=none` (por defecto; las tablas ya existen gracias al SQL)
   - `JPA_SHOW_SQL=false`
   - `PGSSLMODE=require` (por defecto)

El puerto lo asigna Render automáticamente mediante la variable `PORT`.
