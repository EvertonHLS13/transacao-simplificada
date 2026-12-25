# Transação Simplificada

API REST de transferências entre usuários e lojistas, desenvolvida a partir do desafio backend do PicPay como projeto de estudo.

## Fluxo da transferência

```mermaid
flowchart TD
    A([POST /transfer]) --> B[Consultar pagador e recebedor]
    B --> C{Pagador é lojista?}
    C -- Sim --> X([Transferência recusada])
    C -- Não --> D{Saldo suficiente?}
    D -- Não --> X
    D -- Sim --> E{Autorizada pelo serviço externo?}
    E -- Não --> X
    E -- Sim --> F[Atualizar carteiras]
    F --> G[Registrar transação]
    G --> H[Enviar notificação]
    H --> I([Transferência concluída])
```

## Regras de negócio (testadas manualmente)
- CPF/CNPJ e e-mail únicos.
- Usuários comuns enviam e recebem; lojistas apenas recebem.
- Saldo validado antes da transferência.
- Autorização por serviço externo.
- Operação transacional, com reversão em caso de falha.
- Notificação por serviço externo.

## Tecnologias
| Tecnologia | Uso |
|---|---|
| Java 21 e Spring Boot | Base da API REST |
| Spring Data JPA | Persistência e controle transacional |
| PostgreSQL | Banco de dados relacional |
| OpenFeign | Integração com serviços externos |
| BCrypt | Hash das senhas dos dados de teste |
| Docker Compose | Aplicação e banco em containers |

## Arquitetura
- `controller`: entrada HTTP
- `service`: regras de negócio
- `infrastructure`: entidades, repositórios, clientes e exceções

## Como executar
Pré-requisito: Docker.

```bash
git clone https://github.com/EvertonHLS13/transacao-simplificada.git
cd transacao-simplificada
```

Substitua `sua_senha` no `docker-compose.yaml` e execute:

```bash
docker compose up --build
```

## Exemplo de requisição
```bash
curl -i -X POST http://localhost:8080/transfer \
  -H "Content-Type: application/json" \
  -d '{"value": 100.00, "payer": 1, "payee": 3}'
```

## Dados de teste
Criados automaticamente em um banco sem usuários.

| ID | Nome | Tipo | Saldo inicial |
|----|------|------|---------------|
| 1 | Carlos Silva | Comum | 1000.00 |
| 2 | Ana Souza | Comum | 2000.00 |
| 3 | Loja Exemplo | Lojista | 5000.00 |

## Próximos passos
- Testes unitários e de integração
- Integração contínua com GitHub Actions
- Notificação assíncrona com novas tentativas
- Documentação com OpenAPI
- Observabilidade

## Autor
[Everton Holanda](https://github.com/EvertonHLS13)
