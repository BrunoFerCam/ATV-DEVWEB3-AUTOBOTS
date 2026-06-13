# ATV-DEVWEB3-AUTOBOTS

API REST desenvolvida em Spring Boot para disponibilização de informações do sistema AutoManager através de endpoints protegidos por autenticação JWT.

## Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* Banco de dados H2
* Maven

## Execução

### Iniciar a aplicação

```bash
cd sistema
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

A aplicação será iniciada em:

```text
http://localhost:8080
```

## Banco de Dados

Console H2:

```text
http://localhost:8080/h2-console
```

As tabelas são populadas automaticamente através dos scripts de inicialização.

## Autenticação

Obter token JWT (Powershell):

```bash
Invoke-RestMethod `
  -Method POST `
  -Uri "http://localhost:8080/login" `
  -ContentType "application/json" `
  -Body '{"username":"user"}'
```

A resposta retornará um token JWT que deverá ser utilizado nos endpoints protegidos.

Exemplo:

```bash
$token = "COLE_SEU_TOKEN_AQUI"

Invoke-RestMethod `
  -Method GET `
  -Uri "http://localhost:8080/clientes/empresa/1" `
  -Headers @{
    Authorization = "Bearer $token"
  }
```

## Endpoints

### Clientes

```http
GET /clientes/empresa/{idEmpresa}
```

### Funcionários

```http
GET /funcionarios/empresa/{idEmpresa}
```

### Produtos e Serviços

```http
GET /produtos-servicos/empresa/{idEmpresa}
```

### Veículos

```http
GET /veiculos/empresa/{idEmpresa}
```

### Vendas

```http
GET /vendas/empresa/{idEmpresa}
```

Caso implementado:

```http
GET /vendas/empresa/{idEmpresa}?inicio=YYYY-MM-DD&fim=YYYY-MM-DD
```

## Testes

Executar todos os testes:

```bash
cd sistema
./mvnw test
```

## Estrutura do Projeto

* `sistema/`

  * `controles/` — endpoints REST.
  * `entidades/` — entidades JPA.
  * `repositorios/` — acesso aos dados.
  * `security/` — autenticação e autorização JWT.
  * `resources/` — configurações da aplicação e carga inicial de dados.
  * `test/` — testes automatizados.

## Funcionalidades

* Consulta de clientes por empresa.
* Consulta de funcionários por empresa.
* Consulta de produtos e serviços por empresa.
* Consulta de veículos por empresa.
* Consulta de vendas por empresa.
* Proteção dos endpoints através de JWT.
* Persistência utilizando banco H2.
* Testes automatizados.
