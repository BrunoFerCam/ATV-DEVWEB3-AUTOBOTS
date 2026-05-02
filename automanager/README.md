# AutoManager - Sistema de Gestão de Clientes para Oficinas

## Descrição
Sistema de gestão de clientes e operações para oficinas de manutenção veicular, com arquitetura baseada em micro-serviços, desenvolvido em Java com Spring Boot. O projeto implementa CRUD completo para as entidades principais, seguindo o **Richardson Maturity Model (RMM) Nível 3** com HATEOAS.

## 🏆 Richardson Maturity Model (RMM) Implementado

- **Nível 0**: Uso do protocolo HTTP
- **Nível 1**: URIs únicas por recurso
- **Nível 2**: Métodos HTTP corretos (GET, POST, PUT, DELETE)
- **Nível 3**: HATEOAS (links de navegação nas respostas)

## Entidades e Funcionalidades

### Empresa
- Cadastro de empresas (unidades comerciais)
- Associação de usuários a empresas

### Usuário
- Cadastro de usuários
- Associação a empresa
- Definição de tipos: `CLIENTE`, `FORNECEDOR`, `FUNCIONARIO`
- Credenciais de acesso (e-mail e senha)

### Veículo
- Cadastro de veículos vinculados a usuários

### Mercadoria
- Cadastro de mercadorias vinculadas a usuários e veículos

### Serviço
- Cadastro de serviços vinculados a usuários e veículos

## Endpoints REST (RMM Nível 3)

### Empresa
- `GET /empresas` - Listar todas as empresas (HATEOAS)
- `GET /empresas/{id}` - Buscar empresa por ID (HATEOAS)
- `POST /empresas` - Criar nova empresa
- `PUT /empresas/{id}` - Atualizar empresa
- `DELETE /empresas/{id}` - Deletar empresa

### Usuário
- `GET /usuarios` - Listar todos os usuários (HATEOAS)
- `GET /usuarios/{id}` - Buscar usuário por ID (HATEOAS)
- `POST /usuarios` - Criar novo usuário
- `PUT /usuarios/{id}` - Atualizar usuário
- `DELETE /usuarios/{id}` - Deletar usuário
- `GET /usuarios?tipo=CLIENTE` - Filtrar por tipo
- `GET /usuarios?empresa={empresaId}` - Filtrar por empresa

### Veículo
- `GET /veiculos` - Listar todos os veículos (HATEOAS)
- `GET /veiculos/{id}` - Buscar veículo por ID (HATEOAS)
- `POST /veiculos` - Criar novo veículo
- `PUT /veiculos/{id}` - Atualizar veículo
- `DELETE /veiculos/{id}` - Deletar veículo

### Mercadoria
- `GET /mercadorias` - Listar todas as mercadorias (HATEOAS)
- `GET /mercadorias/{id}` - Buscar mercadoria por ID (HATEOAS)
- `POST /mercadorias` - Criar nova mercadoria
- `PUT /mercadorias/{id}` - Atualizar mercadoria
- `DELETE /mercadorias/{id}` - Deletar mercadoria

### Serviço
- `GET /servicos` - Listar todos os serviços (HATEOAS)
- `GET /servicos/{id}` - Buscar serviço por ID (HATEOAS)
- `POST /servicos` - Criar novo serviço
- `PUT /servicos/{id}` - Atualizar serviço
- `DELETE /servicos/{id}` - Deletar serviço

## Exemplos de Payloads

### Criar Empresa
```json
POST /empresas
{
  "razaoSocial": "Oficina Central Ltda",
  "cnpj": "12.345.678/0001-99",
  "nomeFantasia": "Oficina Central",
  "telefone": "(11) 99999-0000",
  "email": "contato@oficinacentral.com",
  "site": "https://oficinacentral.com"
}
```

### Criar Usuário (Funcionário)
```json
POST /usuarios
{
  "nome": "Maria Oliveira",
  "email": "maria@oficinacentral.com",
  "senha": "senhaSegura123",
  "tipoUsuario": "FUNCIONARIO",
  "empresa": { "id": 1 }
}
```

### Criar Veículo
```json
POST /veiculos
{
  "placa": "ABC1D23",
  "marca": "Fiat",
  "modelo": "Uno",
  "cor": "Prata",
  "proprietario": { "id": 2 }
}
```

### Criar Mercadoria
```json
POST /mercadorias
{
  "nome": "Óleo 5W30",
  "categoria": "Lubrificante",
  "preco": 49.90,
  "usuario": { "id": 2 },
  "veiculo": { "id": 1 }
}
```

### Criar Serviço
```json
POST /servicos
{
  "nome": "Troca de Óleo",
  "categoria": "Manutenção",
  "preco": 80.00,
  "usuario": { "id": 2 },
  "veiculo": { "id": 1 }
}
```

## Exemplo de Resposta HATEOAS (Usuário)
```json
{
  "id": 2,
  "nome": "Maria Oliveira",
  "email": "maria@oficinacentral.com",
  "tipoUsuario": "FUNCIONARIO",
  "empresa": { "id": 1, "razaoSocial": "Oficina Central Ltda" },
  "_links": {
    "self": { "href": "http://localhost:8080/usuarios/2" },
    "empresa": { "href": "http://localhost:8080/empresas/1" },
    "veiculos": { "href": "http://localhost:8080/veiculos?proprietario=2" }
  }
}
```

## Tecnologias Utilizadas
- Java 17
- Spring Boot 2.6.3
- Spring Data JPA
- Spring HATEOAS
- H2 Database
- Lombok
- Maven

## Como Executar
```bash
cd automanager
mvn clean compile
mvn spring-boot:run
```

Acesse o console H2 em: http://localhost:8080/h2-console

## Observações
- Todos os endpoints retornam links HATEOAS para navegação entre recursos.
- O campo `senha` do usuário deve ser tratado com segurança (hash, nunca expor em respostas).
- Para associação de usuários a empresas, envie o objeto empresa com o campo `id` no payload do usuário.
- Para associação de mercadorias/serviços a usuários e veículos, envie os objetos com `id` no payload.

## Contribuição
- Siga os padrões REST e RMM nível 3
- Implemente links HATEOAS em todos os recursos
- Documente novos endpoints e exemplos no README 