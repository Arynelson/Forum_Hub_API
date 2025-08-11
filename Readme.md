# FórumHub API

## Sobre o Projeto

A **FórumHub API** é um back-end para uma plataforma de fórum de discussão, focada em tópicos relacionados a cursos de programação. A API permite que os usuários criem, consultem, atualizem e deletem tópicos, com um sistema de autenticação robusto para proteger as rotas.

Este projeto foi desenvolvido como parte de um desafio de programação, com o objetivo de construir uma API REST seguindo as melhores práticas de mercado, utilizando o ecossistema Spring.

---

## Tecnologias Utilizadas

-   **Java 17**
-   **Spring Boot 3**
-   **Spring Web:** Para a construção de endpoints REST.
-   **Spring Data JPA:** Para persistência de dados.
-   **Spring Security:** Para autenticação e autorização.
-   **Maven:** Gerenciador de dependências.
-   **MySQL:** Banco de dados relacional.
-   **Flyway:** Para versionamento e migração do banco de dados.
-   **Lombok:** Para reduzir código boilerplate.
-   **JWT (JSON Web Tokens):** Para a autenticação stateless.

---

## Funcionalidades

-   ✅ **Autenticação:** Geração de token JWT via endpoint `/login`.
-   ✅ **Tópicos (CRUD):**
    -   `POST /topicos`: Cria um novo tópico.
    -   `GET /topicos`: Lista todos os tópicos de forma paginada.
    -   `GET /topicos/{id}`: Detalha um tópico específico.
    -   `PUT /topicos`: Atualiza um tópico existente.
    -   `DELETE /topicos/{id}`: Exclui um tópico.

---

## Como Executar o Projeto

Siga os passos abaixo para configurar e rodar a aplicação em seu ambiente local.

### Pré-requisitos

-   **JDK 17** ou superior instalado.
-   **Maven** instalado.
-   **Docker** e **Docker Compose** (recomendado para o banco de dados).
-   Um cliente de API como [Insomnia](https://insomnia.rest/ ) ou [Postman](https://www.postman.com/ ).

### 1. Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/forumhub-api.git
cd forumhub-api
```

### 2. Configurar o Banco de Dados (MySQL com Docker )

A maneira mais simples de subir o banco de dados é usando o Docker.

1.  Certifique-se de que o Docker está em execução.
2.  No terminal, na raiz do projeto, execute o seguinte comando para criar e iniciar o container do MySQL:

    ```bash
    docker run --name forumhub-mysql -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=forumhubdb -p 3306:3306 -d mysql:8.0
    ```

    Isso irá criar um banco de dados chamado `forumhubdb` com o usuário `root` e senha `root`.

### 3. Configurar Variáveis de Ambiente

A aplicação está configurada para usar as credenciais do banco de dados definidas acima. O segredo do JWT também está definido no arquivo `src/main/resources/application.properties`.

**Para um ambiente de produção, é fortemente recomendado usar variáveis de ambiente em vez de valores fixos no arquivo de propriedades.**

### 4. Executar a Aplicação

1.  Compile e instale as dependências com o Maven:

    ```bash
    mvn clean install
    ```

2.  Execute a aplicação:

    ```bash
    java -jar target/api-0.0.1-SNAPSHOT.jar
    ```

A API estará disponível em `http://localhost:8080`.

---

## Como Usar a API

### 1. Autenticação

Para acessar os endpoints protegidos, primeiro obtenha um token JWT.

-   **Endpoint:** `POST /login`
-   **Corpo (Body ):**
    ```json
    {
        "email": "seu-email@exemplo.com",
        "senha": "sua-senha"
    }
    ```
    *Nota: Para o primeiro acesso, você precisará inserir um usuário diretamente no banco de dados com uma senha criptografada (BCrypt).*

A resposta conterá o token. Copie-o.

### 2. Acessando Endpoints Protegidos

Para todas as outras requisições (CRUD de tópicos), adicione o seguinte cabeçalho (Header):

-   **Key:** `Authorization`
-   **Value:** `Bearer <seu_token_jwt_aqui>`  

### Exemplo: Criar um Tópico

-   **Endpoint:** `POST /topicos`
-   **Cabeçalho:** `Authorization: Bearer ...`
-   **Corpo (Body):**
    ```json
    {
        "titulo": "Minha primeira dúvida",
        "mensagem": "Como configuro o Spring Security do zero?",
        "idAutor": 1,
        "idCurso": 1
    }
    ```

---

## Autor

**[Ary Hauffe Neto]**


