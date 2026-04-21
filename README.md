# AutoManager

API REST para cadastro de clientes, documentos, endereços e telefones.

## Tecnologias
- Java 17
- Spring Boot 3.5.0
- Spring Data JPA
- Spring HATEOAS
- H2 Database
- Maven Wrapper

## Executar
```bash
./mvnw spring-boot:run
```

## H2 Console
- URL: http://localhost:8080/h2-console
- JDBC URL: jdbc:h2:mem:testdb
- Usuário: sa
- Senha: vazia

## Endpoints
- GET /clientes
- GET /documentos
- GET /enderecos
- GET /telefones
- GET /
