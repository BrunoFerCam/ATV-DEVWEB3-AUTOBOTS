# AutoManager

Sistema de gestão de clientes para oficinas de manutenção veicular, desenvolvido em Java com Spring Boot. Implementa CRUD completo para todas as entidades com arquitetura em camadas e seguindo padrões SOLID.

## Descrição

Aplicação backend com operações de cadastro, consulta, atualização e exclusão de clientes, documentos, endereços e telefones, integrados por meio de relacionamentos JPA e acessíveis via API REST.

## Tecnologias

- Java 17
- Spring Boot 2.6.3
- Spring Data JPA
- H2 Database
- Lombok
- Maven

## Estrutura do Projeto

```
src/main/java/com/autobots/automanager/
├── controles/
├── entidades/
├── modelo/
├── repositorios/
├── servicos/
└── AutomanagerApplication.java
```

## Entidades

- Cliente
- Documento
- Endereço
- Telefone

## Relacionamentos

- Cliente → Documentos (OneToMany)
- Cliente → Endereço (OneToOne)
- Cliente → Telefones (OneToMany)

## Como Executar

Pré-requisitos:
- Java 17+
- Maven 3.6+

Comandos:
```bash
cd automanager
mvn clean compile
mvn spring-boot:run
```

Acessos:
- API: http://localhost:8080
- Console H2: http://localhost:8080/h2-console  
  - JDBC URL: `jdbc:h2:mem:testdb`  
  - Username: `sa`  
  - Password: (em branco)

## Endpoints

### Clientes
| Método | Endpoint          |
|--------|------------------|
| GET    | /clientes         |
| GET    | /clientes/{id}    |
| POST   | /clientes         |
| PUT    | /clientes/{id}    |
| DELETE | /clientes/{id}    |

### Documentos
| Método | Endpoint          |
|--------|------------------|
| GET    | /documentos       |
| GET    | /documentos/{id}  |
| POST   | /documentos       |
| PUT    | /documentos/{id}  |
| DELETE | /documentos/{id}  |

### Endereços
| Método | Endpoint          |
|--------|------------------|
| GET    | /enderecos        |
| GET    | /enderecos/{id}   |
| POST   | /enderecos        |
| PUT    | /enderecos/{id}   |
| DELETE | /enderecos/{id}   |

### Telefones
| Método | Endpoint          |
|--------|------------------|
| GET    | /telefones        |
| GET    | /telefones/{id}   |
| POST   | /telefones        |
| PUT    | /telefones/{id}   |
| DELETE | /telefones/{id}   |

## Exemplos de Requisições

### Criar Cliente
```json
POST /clientes
{
  "nome": "João Silva",
  "nomeSocial": "João",
  "dataNascimento": "1990-01-01",
  "dataCadastro": "2024-01-01",
  "endereco": {
    "estado": "São Paulo",
    "cidade": "São Paulo",
    "bairro": "Centro",
    "rua": "Rua das Flores",
    "numero": "123",
    "codigoPostal": "01234-567",
    "informacoesAdicionais": "Apto 45"
  },
  "documentos": [
    { "tipo": "CPF", "numero": "123.456.789-00" },
    { "tipo": "RG", "numero": "12.345.678-9" }
  ],
  "telefones": [
    { "ddd": "11", "numero": "99999-9999" }
  ]
}
```

### Atualizar Cliente
```json
PUT /clientes/1
{
  "nome": "João Silva Santos",
  "nomeSocial": "João Silva"
}
```

## Banco de Dados

- H2 em memória
- Console acessível em `/h2-console`
- Dados de teste carregados automaticamente

## Comandos Úteis

```bash
mvn clean compile
mvn test
mvn clean package
java -jar target/automanager-0.0.1-SNAPSHOT.jar
```
