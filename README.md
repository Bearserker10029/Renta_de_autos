# 🚗 Sistema de Renta de Autos

> Aplicación web desarrollada con Spring Boot y Thymeleaf para gestionar el alquiler de autos como parte de un laboratorio académico.

## 📋 Tabla de Contenidos

- [Descripción](#-descripción-del-proyecto)
- [Tecnologías](#-tecnologías-usadas)
- [Estructura](#-estructura-principal)
- [Flujo Funcional](#-flujo-funcional-implementado)
- [Modelos](#-modelos-de-datos)
- [Estado](#-estado-frente-a-la-consigna)
- [Ejecución](#-cómo-ejecutar)

---

## 📝 Descripción del Proyecto

Una aplicación web que simula un sistema de renta de autos, permitiendo a los usuarios:

✅ Registrar autos con modelo, color, kilometraje y costo por día  
✅ Asignar autos a sedes  
✅ Gestionar seguros para los vehículos  
✅ Registrar rentas de autos con fechas de inicio y fin  
✅ Listar autos, sedes y seguros disponibles  

## 💻 Tecnologías Usadas

| Tecnología | Versión | Uso |
|-----------|---------|-----|
| Java | 25 | Lenguaje base |
| Spring Boot | 4.0.5 | Framework MVC |
| Spring Data JPA | Incluido | Acceso a datos |
| Spring MVC | Incluido | Controladores HTTP |
| Thymeleaf | Starter | Motor de plantillas |
| Maven | Wrapper | Gestor de dependencias |
| Lombok | Latest | Anotaciones de código |
| MySQL | - | Base de datos |

## 📂 Estructura Principal

```
rentadeautos/
├── src/
│   ├── main/
│   │   ├── java/com/example/rentadeautos/
│   │   │   ├── RentaDeAutosApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── AutoController.java
│   │   │   │   ├── SedeController.java
│   │   │   │   └── SeguroController.java
│   │   │   ├── model/
│   │   │   │   ├── Auto.java
│   │   │   │   ├── RentaAuto.java
│   │   │   │   ├── Usuario.java
│   │   │   │   ├── Seguro.java
│   │   │   │   ├── Sede.java
│   │   │   │   └── CredencialesUsuario.java
│   │   │   └── repository/
│   │   │       ├── AutoRepository.java
│   │   │       ├── SedeRepository.java
│   │   │       └── SeguroRepository.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── ListaAuto.html
│   │           ├── NuevoAuto.html
│   │           ├── ListaSede.html
│   │           ├── NuevaSede.html
│   │           ├── ListaSeguro.html
│   │           └── NuevoSeguro.html
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── HELP.md
└── README.md
```

## 🔄 Flujo Funcional Implementado

```
┌─────────────────────────────────────────────────────────────┐
│              FLUJO DE RENTA DE AUTOS                        │
├─────────────────────────────────────────────────────────────┤
│  1. GET /auto/list                                         │
│     ↓ Lista todos los autos disponibles                    │
│                                                             │
│  2. GET /auto/new                                           │
│     ↓ Formulario para nuevo auto                            │
│                                                             │
│  3. POST /auto/save                                          │
│     ↓ Guarda auto en base de datos                          │
│                                                             │
│  4. GET /sede/list                                          │
│     ↓ Lista todas las sedes                                 │
│                                                             │
│  5. GET /seguro/list                                        │
│     ↓ Lista todos los seguros                               │
└─────────────────────────────────────────────────────────────┘
```

| Endpoint | Método | Descripción |
|----------|--------|-------------|
| `/auto/list` | GET | Lista todos los autos |
| `/auto/new` | GET | Formulario de nuevo auto |
| `/auto/save` | POST | Guarda/actualiza auto |
| `/sede/list` | GET | Lista todas las sedes |
| `/sede/new` | GET | Formulario de nueva sede |
| `/seguro/list` | GET | Lista todos los seguros |
| `/seguro/new` | GET | Formulario de nuevo seguro |

## 📊 Modelos de Datos

### Auto
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único |
| `modelo` | String | Modelo del vehículo |
| `color` | String | Color del vehículo |
| `kilometraje` | Integer | Kilómetros recorridos |
| `costoPorDia` | Double | Precio de alquiler diario |
| `sedeIdSede` | Sede | Sede donde se encuentra |

### RentaAuto
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único |
| `fechaInicio` | LocalDate | Fecha de inicio de renta |
| `fechaFin` | LocalDate | Fecha de fin de renta |
| `cancelada` | Byte | Indica si está cancelada |
| `autoIdauto` | Auto | Auto rentado |
| `seguroIdseguro` | Seguro | Seguro asociado |
| `usuarioIdusuario` | Usuario | Usuario que renta |

### Seguro
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único |
| `nombre` | String | Nombre del seguro |
| `tipoCobertura` | String | Tipo de cobertura |
| `precio` | Double | Precio del seguro |

### Sede
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único |
| `nombre` | String | Nombre de la sede |
| `direccion` | String | Dirección de la sede |

## ✅ Estado frente a la Consigna

### ✔️ Implementado

- [x] Controladores para autos, sedes y seguros
- [x] Modelos de datos con JPA (Auto, RentaAuto, Seguro, Sede, Usuario)
- [x] Repositorios con Spring Data JPA
- [x] Vistas de lista y formulario para cada entidad
- [x] Data binding con Thymeleaf
- [x] Relación entre Auto y Sede
- [x] Relación entre RentaAuto, Auto, Seguro y Usuario

### 💡 Observación de Mejora

⚠️ El sistema actualmente no incluye autenticación de usuarios.

**Recomendación:** Agregar un sistema de login y registro de usuarios para:
- Identificar quién realiza cada renta
- Historial de rentas por usuario
- Validación de fechas disponibles

## 🚀 Cómo Ejecutar

### Requisitos Previos

- Java 25+ (o compatible con Spring Boot 4.0.5)
- Maven 3.6+ (incluido como wrapper)
- MySQL 8.0+ (base de datos "Renta de Autos")

### Configurar Base de Datos

Asegúrate de tener MySQL corriendo y crear la base de datos:

```sql
CREATE DATABASE `renta de autos`;
```

### Ejecutar la Aplicación

**En Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**En Linux/macOS:**

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

### Acceder a la Aplicación

Una vez iniciada, abre tu navegador en:

```
http://localhost:8080
```

**Puerto por defecto:** 8080

---

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Thymeleaf Guide](https://www.thymeleaf.org/doc/tutorials/3.0/usingthymeleaf.html)
- [Spring MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)

---

## 📄 Licencia

Este proyecto es de uso académico y educativo como parte de un laboratorio de curso universitario.