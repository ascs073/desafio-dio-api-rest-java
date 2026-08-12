Projeto exemplo REST API em Spring Boot (refatorado)

Resumo
- API simples para gerenciamento de usuários (armazenamento em memória).

Executando localmente

1. Build e executar com Maven:

```bash
mvn clean package
mvn spring-boot:run
```

2. Endpoints principais (JSON):
- `GET /api/usuarios` - lista usuários
- `GET /api/usuarios/{id}` - busca por id
- `POST /api/usuarios` - cria usuário (body: nome, email, senha)
- `PUT /api/usuarios/{id}` - atualiza usuário
- `DELETE /api/usuarios/{id}` - remove usuário

Publicar no GitHub

Se quiser publicar este repositório no GitHub, execute:

```bash
git init
git add .
git commit -m "Refatoração: service, DTOs, exception handler, README"
# Crie um repositório no GitHub (pela web ou CLI) e depois:
git remote add origin git@github.com:SEU_USUARIO/NOME_REPO.git
git branch -M main
git push -u origin main
```

Observações
- O armazenamento é em memória e reinicia quando a aplicação é reiniciada.
- Para produção, substitua pela camada de persistência (JPA/Repository).
# Desafio DIO - API REST Java com Spring Boot

Este projeto é a solução do desafio de API REST da DIO utilizando Spring Boot.

## Endpoints

Base URL: `http://localhost:8080/api/usuarios`

- `GET /api/usuarios` - Lista todos os usuários
- `GET /api/usuarios/{id}` - Busca usuário por ID
- `POST /api/usuarios` - Cria novo usuário
- `PUT /api/usuarios/{id}` - Atualiza usuário
- `DELETE /api/usuarios/{id}` - Remove usuário

## Como executar

```bash
mvn spring-boot:run
```

Ou:

```bash
mvn clean package
java -jar target/desafio-api-rest-java-1.0.0.jar
```

## Exemplo de request

```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"Carlos","email":"carlos@email.com","senha":"123456"}'
```

Estrutura baseada nos exemplos de API REST da DIO.
