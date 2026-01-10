# productos-graphql

## Integrantes
1. Luis Alexander Moreno Saavedra
2. Jerson Reicardo Simbaqueva Buitrago
3. Néstor Vélez Vargas

## Descripción
Aplicación en Quarkus que implementa **CRUD de Producto** vía **GraphQL** usando:
- Quarkus 3.30.6 + Java 17
- GraphQL (SmallRye / MicroProfile GraphQL) en `/graphql`
- MongoDB Atlas con **Mongo Panache reactivo**
- Arquitectura hexagonal (domain / application / adapters)
- Reactividad de punta a punta con **Mutiny (Uni)**

## Requisitos
- JDK 17
- IntelliJ IDEA (Community o Ultimate)
- Acceso a MongoDB Atlas (connection string)
- Gradle 9.*

## Configuración
Definir la variable de entorno (usar un username y password correctos):

```
MONGO_CONNECTION_STRING="mongodb+srv://USER:PASS@CLUSTER/?retryWrites=true&w=majority"
```

## Ejecutar la aplicacion

```bash
gradle --console=plain quarkusDev
```

## Endpoints
- GraphQL: `http://localhost:8082/graphql`
- GraphQL UI (GraphiQL): `http://localhost:8082/q/graphql-ui`

## Ejemplos GraphQL

### Crear
```graphql
mutation {
  crearProducto(input: {nombre: "Café", descripcion: "250g", precio: 22000.50}) {
    id nombre descripcion precio
  }
}
```

### Listar
```graphql
query {
  productos {
    id nombre precio
  }
}
```

### Obtener por id
```graphql
query {
  producto(id: "ID") {
    id nombre descripcion precio
  }
}
```

### Actualizar
```graphql
mutation {
  actualizarProducto(id: "ID", input: {nombre: "Café Premium", descripcion: "250g", precio: 25000}) {
    id nombre precio
  }
}
```

### Eliminar
```graphql
mutation {
  eliminarProducto(id: "ID")
}
```

## Manejo de errores
Las excepciones de aplicación se anotan con `@ErrorCode(...)` para exponer un `extensions.code` en GraphQL:
- `PRODUCTO_VALIDATION`
- `PRODUCTO_NOT_FOUND`
- `PRODUCTO_CONFLICT`
- `INFRA_ERROR`

Se configura además un mensaje genérico para errores no controlados:
- `quarkus.smallrye-graphql.default-error-message=Server Error`
