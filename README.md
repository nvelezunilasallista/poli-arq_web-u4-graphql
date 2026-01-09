# productos-graphql (Quarkus + Java 17 + Mongo Panache + GraphQL + Hexagonal + Reactivo)

Proyecto Quarkus **reactivo de punta a punta** (Mutiny `Uni`) con:
- **GraphQL** (SmallRye / MicroProfile GraphQL) en `/graphql`
- **MongoDB Atlas** usando **MongoDB with Panache** (reactivo)
- **Arquitectura hexagonal** (domain / application / adapters)

## Requisitos
- JDK 17
- IntelliJ IDEA (Community o Ultimate)
- Acceso a MongoDB Atlas (connection string)
- Gradle 9.*

## Configuración
Definir la variable de entorno:
### 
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
