# 🍔 Restaurant API - Ktor

## 📌 Sobre o Projeto

Projeto desenvolvido para a disciplina de Laboratório de Desenvolvimento para Dispositivos Móveis.

A aplicação consiste em uma API REST utilizando Ktor para gerenciamento de produtos e pedidos de um restaurante.

---

## 🚀 Tecnologias Utilizadas

* Kotlin
* Ktor
* Docker
* MySQL

---

## 📦 Funcionalidades

### 🛒 Products

* GET /products
* GET /products/{id}
* POST /products
* PUT /products/{id}
* DELETE /products/{id}

### 📦 Orders

* GET /orders
* GET /orders/{id}
* POST /orders
* PUT /orders/{id}
* DELETE /orders/{id}

---

## 📊 Documentação

Swagger disponível em:

http://localhost:8080/swagger

---

## 🐳 Como rodar o banco (Docker)

```bash
docker-compose up -d
```

---

## ⚙️ Variáveis de ambiente

Crie um arquivo `.env` baseado no `.env.example`:

```env
DB_HOST=localhost
DB_PORT=3306
DB_NAME=restaurant
DB_USER=root
DB_PASSWORD=root
```

---

## ▶️ Como rodar a aplicação

1. Abra o projeto no Android Studio
2. Aguarde o Gradle carregar
3. Execute o arquivo `Application.kt`

---

## 🧱 Estrutura do Projeto

```
src/
 └── main/
      ├── kotlin/
      │    ├── routes/
      │    ├── models/
      │    └── repository/
      │
      └── resources/
           └── db/
```

---

## 🧠 Objetivo Acadêmico

* Implementar API com Ktor
* Aplicar padrão Repository
* Utilizar Docker
* Trabalhar com documentação Swagger

---

## 👨‍💻 Autor

Lucas do Nascimento Miura
