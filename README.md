# Grocery Store - Sistema de Gestión de Abarrotes

Sistema web full-stack para la gestión de productos de abarrotes con cálculo automático de descuentos e IGV.

## 📋 Caso de Uso

Una empresa de abarrotes necesita un sistema que:
- Gestione productos con información básica (código, descripción, precio de costo, stock, tipo)
- Aplique automáticamente un **10% de descuento** sobre el precio de costo cuando el stock supera las 20 unidades
- Calcule el **IGV (18%)** sobre el precio con descuento aplicado
- Permita filtrar productos por tipo (Gaseosas, Lácteos, Conservas) y por precio máximo
- Muestre el precio final de venta incluyendo descuentos e impuestos

## 🚀 Stack Tecnológico

### Backend
- **Java 21**
- **Spring Boot 3.4.1**
- **Spring Data JPA** - Persistencia de datos
- **Hibernate** - ORM
- **PostgreSQL** - Base de datos
- **Maven** - Gestión de dependencias

### Frontend
- **Angular 21**
- **Angular Material** - Componentes UI
- **TypeScript**
- **RxJS** - Programación reactiva

### Infraestructura
- **Docker** - Contenedor de PostgreSQL
- **Docker Compose** - Orquestación de servicios

## 🏗️ Arquitectura

El proyecto sigue una arquitectura de **tres capas** con separación clara de responsabilidades:

### Backend (Spring Boot)
```
├── Entity Layer - Modelos de datos (Product, ProductType)
├── Repository Layer - Acceso a datos (ProductRepository)
├── Service Layer - Lógica de negocio (ProductService)
└── Controller Layer - API REST (ProductController)
```

### Frontend (Angular)
```
├── Models - Interfaces TypeScript (Product, ProductType)
├── Services - Comunicación HTTP (ProductService)
└── Components - UI y presentación (ProductList)
```

## 📦 Componentes Principales

### Backend
- **Product**: Entidad JPA con métodos de cálculo de precios
- **ProductRepository**: Repositorio con queries personalizadas
- **ProductService**: Lógica de negocio y operaciones CRUD
- **ProductController**: Endpoints REST para gestión de productos
- **DataInitializer**: Carga de datos iniciales de prueba

### Frontend
- **ProductService**: Cliente HTTP para consumir la API REST
- **ProductList**: Componente principal con tabla de productos y filtros
- **Product Model**: Interfaz TypeScript para el modelo de producto

## 🔧 Requisitos Previos

- **Java 21** o superior
- **Node.js 18+** y npm
- **Docker** y Docker Compose
- **Git**

## 🚀 Instrucciones de Ejecución

### 1. Clonar el repositorio

```bash
git clone <repository-url>
cd oss-ef-grocery-store
```

### 2. Levantar la Base de Datos

```bash
# Iniciar PostgreSQL en Docker
docker-compose up -d

# Verificar que el contenedor está corriendo
docker ps
```

La base de datos estará disponible en:
- **Host**: localhost
- **Puerto**: 5432
- **Database**: grocery_store
- **Usuario**: admin
- **Contraseña**: admin123

### 3. Ejecutar el Backend (Spring Boot)

```bash
cd backend

# Dar permisos de ejecución (solo en Linux/Mac)
chmod +x mvnw

# Ejecutar la aplicación
./mvnw spring-boot:run

# En Windows
mvnw.cmd spring-boot:run
```

El backend estará disponible en `http://localhost:8080`

**Endpoints principales:**
- `GET /api/products` - Listar todos los productos
- `GET /api/products/{id}` - Obtener producto por ID
- `POST /api/products` - Crear producto
- `PUT /api/products/{id}` - Actualizar producto
- `DELETE /api/products/{id}` - Eliminar producto
- `GET /api/products/search/tipo/{tipo}` - Buscar por tipo
- `GET /api/products/search/precio?max={precio}` - Buscar por precio

### 4. Ejecutar el Frontend (Angular)

```bash
cd frontend

# Instalar dependencias (solo la primera vez)
npm install

# Ejecutar la aplicación
ng serve
```

El frontend estará disponible en `http://localhost:4200`

## 🎯 Funcionalidades

### Gestión de Productos
- Listado de productos con información completa
- Visualización de precios calculados automáticamente
- Indicador visual de descuentos aplicados

### Filtros de Búsqueda
- **Filtro por tipo**: Gaseosas, Lácteos, Conservas
- **Filtro por precio**: Productos con precio de costo menor a un valor especificado
- **Filtros combinados**: Aplicación simultánea de ambos filtros

### Cálculos Automáticos
- **Descuento**: 10% sobre precio de costo si stock > 20
- **Precio sin impuesto**: Precio de costo - descuento
- **IGV**: 18% sobre precio sin impuesto
- **Precio de venta**: Precio sin impuesto + IGV

## 🗄️ Modelo de Datos

### Entidad Product

| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | Long | Identificador único |
| codigo | String | Código del producto |
| descripcion | String | Descripción del producto |
| precioCosto | BigDecimal | Precio de costo |
| stock | Integer | Cantidad en stock |
| tipo | ProductType | Tipo de producto (GASEOSAS, LACTEOS, CONSERVAS) |

## 🧪 Datos de Prueba

La aplicación incluye 12 productos de prueba distribuidos en:
- 4 productos tipo GASEOSAS
- 4 productos tipo LACTEOS
- 4 productos tipo CONSERVAS

Los productos tienen diferentes niveles de stock para demostrar el cálculo de descuentos.

## 📄 Licencia

Este proyecto es de **uso educativo** y fue desarrollado como parte de una evaluación académica.

## 👥 Contribuciones

Este es un proyecto educativo. No se aceptan contribuciones externas.

## 📞 Soporte

Para consultas sobre el proyecto, referirse a la documentación del código o contactar al desarrollador.
