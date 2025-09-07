# Posto de Combustível API

Sistema de gerenciamento para posto de combustível desenvolvido com Spring Boot.

## Tecnologias

- Java 21
- Spring Boot 3.5.5
- Spring Data JPA
- H2 Database
- Lombok
- SpringDoc OpenAPI (Swagger)
- Maven

## Funcionalidades

- **Tipos de Combustível**: Gerenciar diferentes tipos de combustível
- **Bombas de Combustível**: Controlar bombas do posto
- **Abastecimentos**: Registrar operações de abastecimento

## Endpoints

### Tipos de Combustível
- `GET /tiposDeCombustivel` - Listar todos os tipos
- `POST /tiposDeCombustivel` - Criar novo tipo
- `GET /tiposDeCombustivel/{id}` - Buscar por ID
- `PUT /tiposDeCombustivel` - Atualizar tipo
- `DELETE /tiposDeCombustivel/{id}` - Deletar tipo

### Bombas de Combustível
- `GET /bombasDeCombustivel` - Listar todas as bombas
- `POST /bombasDeCombustivel` - Criar nova bomba
- `GET /bombasDeCombustivel/{id}` - Buscar por ID
- `PUT /bombasDeCombustivel` - Atualizar bomba
- `DELETE /bombasDeCombustivel/{id}` - Deletar bomba

### Abastecimentos
- `GET /abastecimento` - Listar abastecimentos
- `POST /abastecimento` - Registrar abastecimento
- `GET /abastecimento/{id}` - Buscar por ID
- `PUT /abastecimento` - Atualizar abastecimento
- `DELETE /abastecimento/{id}` - Deletar abastecimento

## Como Executar

1. Clone o repositório
2. Execute: `./mvnw spring-boot:run`
3. Acesse: http://localhost:8080

## Documentação da API

- Swagger UI: http://localhost:8080/swagger-ui.html
- Console H2: http://localhost:8080/h2-console
  - URL: `jdbc:h2:file:./data/posto_combustivel_db`
  - Usuário: `fernando`
  - Senha: (vazio)

## Estrutura do Projeto

```
src/main/java/com/fernando_rocha/posto_combustivel/
├── controller/          # Controllers REST
├── service/            # Lógica de negócio
├── infrastructure/
│   ├── entities/       # Entidades JPA
│   └── repositories/   # Repositórios
└── PostoCombustivelApplication.java
```