# 💸 Transação Simplificada

API REST de pagamentos para transferências entre usuários e lojistas.
Projeto de estudo desenvolvido a partir do **desafio backend Java Júnior do PicPay**.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue)
![Docker](https://img.shields.io/badge/Docker-2496ED)

## ✅ Validações do desafio (testadas manualmente)
- Usuários comuns enviam e recebem; lojistas apenas recebem.
- O saldo é validado antes da transferência.
- Um serviço externo autoriza a operação.
- A transferência é transacional, com reversão em caso de falha.
- A notificação é enviada por um serviço externo.

## Tecnologias
Java 21, Spring Boot, Spring Data JPA, OpenFeign, PostgreSQL, BCrypt, Lombok, Maven e Docker.

## Arquitetura
Camadas: controller, service e infrastructure.

## Como executar
Troque `sua_senha` no `docker-compose.yaml` e rode:

    docker compose up --build

## Dados de teste
Criados automaticamente quando não há usuários no banco:

| ID | Nome | Tipo | Saldo inicial |
|----|------|------|---------------|
| 1 | Carlos Silva | Comum | 1000.00 |
| 2 | Ana Souza | Comum | 2000.00 |
| 3 | Loja Exemplo | Lojista | 5000.00 |

## Endpoint
`POST /transfer`

    {
      "value": 100.00,
      "payer": 1,
      "payee": 2
    }


## Autor
[Everton Holanda](https://github.com/EvertonHLS13)
