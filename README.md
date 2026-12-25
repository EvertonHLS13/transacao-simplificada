# 💸 Transação Simplificada

API REST de transferências entre usuários e lojistas, desenvolvida a partir do **desafio backend do PicPay** como projeto de estudo.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-brightgreen)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-blue)
![Docker](https://img.shields.io/badge/Docker-2496ED)

## 🔄 Fluxo da transferência

```mermaid
flowchart TD
    A[POST /transfer] --> B[Busca pagador e recebedor]
    B --> C{Pagador é lojista?}
    C -- Sim --> X[Transferência recusada]
    C -- Não --> D{Saldo suficiente?}
    D -- Não --> X
    D -- Sim --> E{Autorizador aprova?}
    E -- Não --> X
    E -- Sim --> F[Atualiza carteiras e registra transação]
    F --> G[Envia notificação]
```

## ✅ Regras de negócio (testadas manualmente)
- CPF/CNPJ e e-mail únicos.
- Usuários comuns enviam e recebem; lojistas apenas recebem.
- Saldo validado antes da transferência.
- Consulta a um [autorizador externo](https://util.devi.tools/api/v2/authorize).
- Operação transacional, com reversão em caso de falha.
- Notificação por um [serviço externo](https://util.devi.tools/api/v1/notify).

## 🛠️ Tecnologias e escolhas
| Tecnologia | Uso |
|---|---|
| Java 21 e Spring Boot | Base da API REST |
| Spring Data JPA | Persistência e controle transacional |
| PostgreSQL | Banco relacional, adequado a operações financeiras |
| OpenFeign | Clientes HTTP declarativos |
| BCrypt | Hash das senhas dos dados de teste |
| Docker Compose | Ambiente com aplicação e banco |

## 📁 Arquitetura em camadas
- `controller`: entrada HTTP
- `service`: regras de negócio
- `infrastructure`: entidades, repositórios, clientes e exceções

## 🚀 Como executar
Pré-requisito: Docker. Troque `sua_senha` no `docker-compose.yaml` e rode:

```bash
git clone https://github.com/EvertonHLS13/transacao-simplificada.git
cd transacao-simplificada
docker compose up --build
```

## 📬 Endpoint

```bash
curl -i -X POST http://localhost:8080/transfer \
  -H "Content-Type: application/json" \
  -d '{"value": 100.00, "payer": 1, "payee": 3}'
```

## 🧪 Dados de teste
Criados automaticamente em um banco sem usuários:

| ID | Nome | Tipo | Saldo inicial |
|----|------|------|---------------|
| 1 | Carlos Silva | Comum | 1000.00 |
| 2 | Ana Souza | Comum | 2000.00 |
| 3 | Loja Exemplo | Lojista | 5000.00 |

## 🔭 Próximos passos
- Testes unitários e de integração
- CI com GitHub Actions
- Notificação assíncrona com mensageria e novas tentativas
- Documentação com OpenAPI
- Observabilidade

## 👤 Autor
[Everton Holanda](https://github.com/EvertonHLS13)
