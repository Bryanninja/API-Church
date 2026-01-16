# ✝️ API de Pregações - Betel Sermons

![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-yellow) ![Java](https://img.shields.io/badge/Java-17-orange) ![Spring](https://img.shields.io/badge/Spring-Boot_3-green)

Este repositório contém o Back-end da aplicação **Betel Sermons**, uma API RESTful desenvolvida para gerenciar o acervo de cultos e pregações da Igreja.

O projeto utiliza **Java com Spring Boot** e foca na segurança e integridade dos dados, implementando um sistema de autenticação via token (JWT) onde apenas administradores podem gerenciar o conteúdo, enquanto o acesso de leitura é público.

---

## ✨ Funcionalidades

- **CRUD de Pregações:** Cadastro, Leitura, Atualização e Deleção de sermões (com links de vídeo e fotos).
- **Autenticação JWT:** Sistema de login seguro. Apenas usuários autenticados recebem o token para operações de escrita.
- **Upload de Arquivos:** Endpoint dedicado para gerenciamento de imagens (capas das pregações).
- **Segurança (Role Based):**
  - 🔓 **Público:** Listar e visualizar pregações.
  - 🔒 **Privado (Admin):** Criar, editar e excluir registros.

---

## 🛠️ Tecnologias Utilizadas

* **Core:** Java 17, Spring Boot 3
* **Segurança:** Spring Security, JWT (Auth0)
* **Dados:** Spring Data JPA, MySQL
* **Ferramentas:** Maven, Lombok
* **Arquitetura:** REST API, Controller-Service-Repository

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* [JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou superior.
* [MySQL](https://dev.mysql.com/downloads/mysql/) rodando.
* [Maven](https://maven.apache.org/download.cgi) (ou use o wrapper do projeto).

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/Bryanninja/betel-api.git](https://github.com/Bryanninja/betel-api.git)
    cd betel-api
    ```

2.  **Configure o Banco de Dados:**
    * Crie um schema no seu MySQL:
    ```sql
    CREATE DATABASE ibbetel;
    ```

3.  **Variáveis de Ambiente:**
    * Abra o arquivo `src/main/resources/application.properties` e configure suas credenciais:
    ```properties
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    # Chave para assinar os tokens (use uma string longa e aleatória)
    api.security.token.secret=sua_chave_secreta_aqui
    ```

4.  **Execute a Aplicação:**
    ```bash
    mvn spring-boot:run
    ```

5.  **Acesso Admin Inicial:**
    * Ao rodar pela primeira vez, o sistema criará um usuário padrão (via `CommandLineRunner` ou `data.sql` se configurado):
    * **User:** `admin` / **Senha:** `admin123` (exemplo)

---

## 📖 Documentação dos Endpoints

URL Base: `http://localhost:8080`

### 🔐 Autenticação

| Método | Endpoint | Descrição | Auth? |
|---|---|---|---|
| `POST` | `/api/auth/login` | Recebe usuário/senha e retorna o **Token JWT**. | ❌ Não |
| `POST` | `/api/auth/register` | Cria um novo administrador (se habilitado). | ⚠️ Admin |

### 📖 Pregações (Sermons)

| Método | Endpoint | Descrição | Auth? |
|---|---|---|---|
| `GET` | `/api/sermons` | Lista todas as pregações cadastradas. | ❌ Não |
| `GET` | `/api/sermons/{id}` | Busca os detalhes de uma pregação específica. | ❌ Não |
| `POST` | `/api/sermons` | Cria uma nova pregação. | ✅ Sim |
| `PUT` | `/api/sermons/{id}` | Atualiza dados de uma pregação. | ✅ Sim |
| `DELETE` | `/api/sermons/{id}` | Remove uma pregação do banco. | ✅ Sim |

**Exemplo de JSON para Criação (`POST /api/sermons`):**

```json
{
  "title": "O Poder da Fé",
  "description": "Pregação de domingo sobre hebreus 11.",
  "videoUrl": "[https://youtube.com/](https://youtube.com/)...",
  "coverImage": "url_da_imagem.jpg",
  "preacher": "Pastor João"
}
