# ApiAutenticacao

Microsserviço REST responsável pela **autenticação e gerenciamento de usuários**, desenvolvido com **Java 21** e **Spring Boot**, como parte de uma aplicação baseada em microsserviços.

O projeto foi desenvolvido durante a formação Full Stack e integra o ecossistema **WebAgenda**, juntamente com o frontend Angular/TypeScript e o microsserviço responsável pelo gerenciamento de agendamentos.

## Tecnologias

* Java 21
* Spring Boot 3.5.6
* Spring Web
* Spring Data JPA
* Hibernate
* PostgreSQL 16
* JWT (JSON Web Token)
* Bean Validation
* Lombok
* OpenAPI / Swagger
* Maven
* Docker
* Docker Compose
* JUnit / Spring Boot Test
* JavaFaker

## Arquitetura

O `ApiAutenticacao` faz parte do ecossistema **WebAgenda**, composto por frontend e microsserviços independentes.

```text
                    WebAgenda
                       |
             Angular + TypeScript
                       |
          +------------+------------+
          |                         |
      ApiAgenda              ApiAutenticacao
       :8081                     :8088
          |                         |
     PostgreSQL                PostgreSQL
       :5432                     :5432
```

A separação dos serviços permite que as responsabilidades relacionadas à autenticação sejam mantidas de forma independente do gerenciamento dos agendamentos.

## Funcionalidades

O projeto possui uma estrutura voltada para autenticação e gerenciamento de usuários, utilizando:

* Autenticação baseada em JWT
* Persistência de usuários utilizando JPA/Hibernate
* Banco de dados PostgreSQL
* Validação de dados
* Documentação da API com Swagger/OpenAPI
* API REST
* Persistência de dados utilizando PostgreSQL
* Execução da aplicação através de containers Docker

## JWT

A autenticação utiliza **JSON Web Token (JWT)** para geração e validação dos tokens.

A implementação utiliza a biblioteca **JJWT (JSON Web Token for Java)**.

A chave utilizada para o funcionamento do JWT está configurada na propriedade:

```properties
chave_jwt=apiautenticacao-cotiinformatica
```

> Para ambientes reais, recomenda-se utilizar variáveis de ambiente ou um mecanismo de gerenciamento de secrets para armazenar informações sensíveis.

## Banco de Dados

O projeto utiliza **PostgreSQL 16** com **Spring Data JPA e Hibernate**.

Configuração utilizada:

```text
Banco:       db_autenticacao
Usuário:     user_coti
PostgreSQL:  16
```

O Hibernate está configurado para atualização automática da estrutura do banco:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Durante o desenvolvimento, as consultas SQL também podem ser visualizadas através da configuração:

```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## Docker

O projeto possui configuração Docker Compose para executar a API e o PostgreSQL em containers separados.

### Containers

| Container                    | Tecnologia         | Porta  |
| ---------------------------- | ------------------ | ------ |
| `springboot-autenticacaoapi` | Java / Spring Boot | `8088` |
| `postgres-autenticacaoapi`   | PostgreSQL 16      | `5435` |

A API utiliza a porta `8088`:

```text
http://localhost:8088
```

O PostgreSQL utiliza a porta `5435` no host e `5432` internamente no container.

```text
Host:       localhost:5435
Container:  postgres:5432
```

Os containers utilizam uma rede Docker dedicada:

```text
autenticacaoapi-network
```

O banco utiliza ainda um volume Docker para persistência dos dados:

```text
postgres_data
```

## Executando o projeto

### Pré-requisitos

* Java 21
* Maven
* Docker
* Docker Compose
* Git

### Clonar o repositório

```bash
git clone https://github.com/Michel-Gomes/ApiAutenticacao.git
```

Acesse o diretório:

```bash
cd ApiAutenticacao
```

### Executar com Docker Compose

```bash
docker compose up --build
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8088
```

## Documentação da API

A API utiliza **SpringDoc OpenAPI** para disponibilizar a documentação dos endpoints.

Após iniciar a aplicação, a documentação pode ser acessada através do Swagger UI:

```text
http://localhost:8088/swagger-ui/index.html
```

## Testes

O projeto possui testes utilizando o **Spring Boot Test**.

Para executar os testes com Maven:

```bash
./mvnw test
```

No Windows:

```bash
mvnw.cmd test
```

## Estrutura do projeto

A aplicação segue uma organização baseada na separação de responsabilidades entre os diferentes componentes da API.

```text
src
└── main
    └── java
        └── br
            └── com
                └── cotiinformatica
                    ├── configurations
                    ├── controllers
                    ├── dtos
                    ├── entities
                    ├── enums
                    ├── factories
                    ├── filters
                    ├── repositories
                    ├── sql
                    └── AutenticacaoApiApplication.java
```

A estrutura separa responsabilidades relacionadas a:

* Controllers
* DTOs
* Entidades
* Repositórios
* Configurações
* Filtros
* Enumerações
* Factories
* Scripts SQL

## Projeto relacionado

O `ApiAutenticacao` faz parte do projeto **WebAgenda**, desenvolvido utilizando uma arquitetura baseada em microsserviços.

Repositórios relacionados:

* **ApiAgenda** — gerenciamento de agendamentos
* **ApiAutenticacao** — autenticação e gerenciamento de usuários
* **WebAgenda** — aplicação frontend desenvolvida com Angular e TypeScript

## Objetivo do projeto

Este projeto foi desenvolvido com o objetivo de praticar conceitos de desenvolvimento backend e arquitetura de aplicações, incluindo:

* Desenvolvimento de APIs REST
* Java e Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Autenticação com JWT
* Bean Validation
* Documentação de APIs com OpenAPI/Swagger
* Docker e Docker Compose
* Separação de responsabilidades
* Arquitetura baseada em microsserviços
* Testes automatizados

## Autor

**Michel Gomes**
