# 🚀 API REST em Java

> Projeto desenvolvido para prática de arquitetura em camadas, CRUD completo e integração com banco de dados utilizando Spring Boot.

---

## 📌 Sobre o Projeto

Esta aplicação é uma **API REST** construída em **Java** com foco em boas práticas de desenvolvimento backend, organização de código e separação de responsabilidades.

Ela permite operações completas de **CRUD** (Criar, Listar, Atualizar e Deletar registros), seguindo o padrão REST.

---

## 🛠️ Tecnologias Utilizadas

- ☕ Java  
- 🌱 Spring Boot  
- 🗄️ MySQL  
- 🔗 JPA / Hibernate  
- 🧰 Maven  
- 📬 Postman (para testes)

---

## 🧱 Arquitetura do Projeto

O projeto segue o padrão de arquitetura em camadas:

```
src/main/java
 ├── controller   → 🎮 Endpoints da API
 ├── service      → 🧠 Regras de negócio
 ├── repository   → 💾 Comunicação com o banco
 ├── model        → 📦 Entidades
 └── config       → ⚙️ Configurações
```

📌 Separação clara de responsabilidades  
📌 Código organizado e escalável  
📌 Fácil manutenção e expansão  

---

## 🔥 Funcionalidades

- ➕ Criar registro
- 📄 Listar todos os registros
- 🔎 Buscar por ID
- ✏️ Atualizar registro
- ❌ Deletar registro
- ⚠️ Tratamento de exceções
- 📊 Retorno em formato JSON

---

## 📡 Endpoints da API

| Método | Endpoint        | Descrição              |
|--------|-----------------|------------------------|
| GET    | `/api`          | Lista todos            |
| GET    | `/api/{id}`     | Busca por ID           |
| POST   | `/api`          | Cria novo registro     |
| PUT    | `/api/{id}`     | Atualiza registro      |
| DELETE | `/api/{id}`     | Remove registro        |

---

## ▶️ Como Executar o Projeto

### 1️⃣ Clone o repositório

```bash
git clone <url-do-repositorio>
```

### 2️⃣ Acesse a pasta

```bash
cd nome-do-projeto
```

### 3️⃣ Configure o banco de dados

Edite o arquivo `application.properties` com suas credenciais:

```
spring.datasource.url=jdbc:mysql://localhost:3306/seu_banco
spring.datasource.username=root
spring.datasource.password=senha
```

### 4️⃣ Execute o projeto

```bash
mvn spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8080
```

---

## 🧪 Testando a API

Você pode testar utilizando:

- 📬 Postman  
- 🌐 Insomnia  
- 🖥️ Navegador (para GET)

---

## 📚 Conceitos Aplicados

- 🌐 RESTful API
- 🔄 Injeção de Dependência
- 🧩 Programação Orientada a Objetos
- 🗃️ Persistência com JPA
- 📦 JSON
- ⚠️ Exception Handling
- 🏗️ Arquitetura em Camadas

---

## 🎯 Objetivo do Projeto

Consolidar conhecimentos em desenvolvimento backend Java, estruturação de API REST e integração com banco de dados relacional.

---

## 👨‍💻 Desenvolvedor

Desenvolvido com dedicação por Leandro💻✨  

---

## 📄 Licença

Projeto para fins educacionais 🎓
