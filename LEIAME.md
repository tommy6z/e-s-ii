# Entrega - Tutorial para Desenvolvimento de APIs REST

Grupo 6

Fábio Almeida de Siqueira;

Luana Nosvitz Lisboa e

Lucas Abdala Martins.

## Conteúdo

- `junit5tutorial/` - Parte I: testes unitarios e suite de teste com JUnit 5 (Cap. 1)
- `springtutorial/` - Partes II e III: Spring Data JPA (Cap. 2), API RESTful (Cap. 4) e
  documentacao com OpenAPI 3 / Swagger (Cap. 5)

## 0. versão java

sdk install java 21.0.2-tem //instalar java 21

sdk use java 21.0.2-tem //definir versão como ativa na sessão

sdk default java 21.0.2-tem // tornar versão padrão em todos os codespaces github
nota: se usar github codespaces, haverá outras urls de acesso

## 1. junit5tutorial

Projeto Maven puro. Para executar:

```
mvn test
```

Classes:
- `Vector.java` (main) - metodos `equal` e `size`
- `VectorTest.java` (test) - testes com `@BeforeAll`, `@AfterAll`, `@Order`
- `suite/VectorEqualTest.java`, `suite/VectorSizeTest.java`, `suite/JUnitTestSuite.java`

## 2. springtutorial

### Subindo o banco (MySQL + phpMyAdmin via Docker)

Na pasta `springtutorial`:

```
docker-compose up -d
```

Isso sobe o MySQL na porta 3306 (usuario `root`, senha `aluno`) ja com o database
`springtutorialjpa` criado, e o phpMyAdmin em http://localhost:8080.

### Executando a aplicacao

```
mvn spring-boot:run
```

A API responde na porta **8084**. As tabelas sao criadas automaticamente pelo
Hibernate (`spring.jpa.hibernate.ddl-auto=update`).

### Endpoints (base: http://localhost:8084/entidade/v1)

| Metodo | Rota      | Descricao                        |
|--------|-----------|----------------------------------|
| GET    | `/`       | lista todas as pessoas fisicas   |
| GET    | `/{cpf}`  | consulta uma pessoa pelo CPF     |
| POST   | `/`       | insere uma pessoa (corpo: FisicaDTO em JSON) |
| PUT    | `/`       | atualiza uma pessoa (corpo: FisicaDTO em JSON) |
| DELETE | `/{cpf}`  | exclui uma pessoa pelo CPF       |

### Documentacao (Cap. 5)

- Pagina inicial: http://localhost:8084/
- OpenAPI (JSON): http://localhost:8084/api-docs
- Swagger UI: http://localhost:8084/swagger-ui-entity.html

### Testes da camada service (Secao 2.5)

Os testes de `FisicaServiceTest` estao anotados com `@Disabled`. Comente a anotacao
do teste que quiser rodar. Lembre-se que `cpf` e `acesso_usuario` sao campos unicos:
troque os valores a cada nova insercao.

### Exemplo de JSON para POST / PUT

```json
{
  "usuario": "springBoot",
  "senha": "123mudar",
  "telefoneResidencial": "3333-4444",
  "telefoneComercial": "3333-5555",
  "celular": "98888-7777",
  "email": "juca@chaves.com.br",
  "nome": "Juca Chaves",
  "cpf": "111.222.333-45",
  "dataNascimento": "2020-07-24T11:58:58.911-0300",
  "endereco": [
    {
      "rua": "Avenida 24A",
      "numero": 1515,
      "bairro": "Bela Vista",
      "cep": "13506-900",
      "cidade": "Rio Claro",
      "estado": "SP"
    }
  ]
}
```
