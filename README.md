# 💸 Transação Simplificada

API REST de pagamentos para transferências entre usuários e lojistas.
Projeto de estudo baseado em um desafio backend Java Júnior.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue)
![Docker](https://img.shields.io/badge/Docker-2496ED)

## Regras de negócio
- Usuários comuns enviam e recebem; lojistas apenas recebem.
- O saldo é validado antes da transferência.
- Um serviço externo autoriza a operação.
- A transferência é transacional.
- O envio de notificação é feito por um serviço externo.

## Tecnologias
Java 21, Spring Boot, Spring Data JPA, OpenFeign, PostgreSQL, Lombok, Maven e Docker.

## Arquitetura
Camadas: controller, service e infrastructure (entity, repository, clients, exceptions).

## Como executar
Troque `sua_senha` no `docker-compose.yaml` e rode:

    docker compose up --build

## Endpoint
`POST /transfer`

    {
      "value": 100.00,
      "payer": 1,
      "payee": 2
    }

É preciso ter usuários e carteiras cadastrados no banco.

## Próximos passos
- Testes unitários e de integração
- Documentação com OpenAPI
- Criptografia de senhas

## Autor
[Everton Holanda](https://github.com/EvertonHLS13)
