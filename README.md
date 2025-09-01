# API de Pregações - Betel Sermons

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)

Este repositório contém o backend da aplicação Betel Sermons, uma API RESTful desenvolvida em Java com Spring Boot. A API gerencia o cadastro e a visualização de pregações, com um sistema de autenticação para proteger as rotas administrativas.

---

## ✨ Funcionalidades

-   **CRUD de Pregações:** Cadastro, Leitura, Atualização e Deleção de Pregações.
-   **Autenticação JWT:** Sistema de login para administradores com autenticação via JSON Web Token.
-   **Upload de Imagens:** Endpoint dedicado para o upload de imagens associadas às pregações.
-   **Acesso Público:** Endpoints abertos para a listagem e visualização dos detalhes das pregações por qualquer usuário.
-   **Segurança:** Rotas de criação, edição e exclusão protegidas, acessíveis apenas por administradores autenticados.

---

## 🛠️ Tecnologias Utilizadas

-   **Java 17**
-   **Spring Boot 3**
-   **Spring Security** (Autenticação e Autorização)
-   **Spring Data JPA** (Persistência de dados)
-   **MySQL** (Banco de dados relacional)
-   **Maven** (Gerenciador de dependências)
-   **Lombok** (Redução de código boilerplate)
-   **JWT (Java JWT da Auth0)** (Geração e validação de tokens)

---

## 🚀 Como Executar o Projeto

Siga os passos abaixo para executar o projeto localmente.

### Pré-requisitos

-   [Java Development Kit (JDK) 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou superior.
-   [Apache Maven](https://maven.apache.org/download.cgi) instalado.
-   Um servidor de banco de dados [MySQL](https://dev.mysql.com/downloads/mysql/) rodando.
-   Uma ferramenta de teste de API, como [Postman](https://www.postman.com/) ou [Insomnia](https://insomnia.rest/).

### Passos para Instalação

1.  **Clone o repositório:**
    ```sh
    git clone [URL_DO_SEU_REPOSITORIO_GIT]
    cd [NOME_DA_PASTA_DO_PROJETO]
    ```

2.  **Configure o Banco de Dados:**
    - Crie um novo banco de dados (schema) no seu MySQL com o nome `ibbetel`.
    ```sql
    CREATE DATABASE ibbetel;
    ```

3.  **Configure as Variáveis de Ambiente:**
    - Abra o arquivo `src/main/resources/application.properties`.
    - Altere as propriedades `spring.datasource.username` e `spring.datasource.password` com as suas credenciais do MySQL.
    - Se desejar, altere a chave secreta do JWT em `api.security.token.secret`.
    ```properties
    spring.datasource.username=SEU_USUARIO_MYSQL
    spring.datasource.password=SUA_SENHA_MYSQL
    api.security.token.secret=outra-chave-super-secreta
    ```

4.  **Execute a Aplicação:**
    - Pelo terminal, na raiz do projeto, execute o comando Maven:
    ```sh
    mvn spring-boot:run
    ```
    - Ou execute a classe principal `BetelSermonsApplication.java` pela sua IDE.

5.  **Usuário Admin Padrão:**
    - Na primeira vez que a aplicação iniciar, um usuário administrador padrão será criado com as seguintes credenciais:
      - **username:** `admin`
      - **password:** `admin123`
    - Use essas credenciais para fazer o login e obter o token de autenticação.

---

## 📖 Endpoints da API

A URL base para a API é `http://localhost:8080`.

### Autenticação

| Método HTTP | Endpoint           | Descrição                                 | Necessita Autenticação? |
|-------------|--------------------|-------------------------------------------|-------------------------|
| `POST`      | `/api/auth/login`  | Realiza o login do administrador e retorna um token JWT. | Não                     |

**Exemplo de corpo da requisição `(Request Body)`:**
```json
{
    "username": "admin",
    "password": "admin123"
}
