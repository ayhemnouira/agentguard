# AgentGuard

**Security gateway that controls what AI agents are allowed to do.**

Like a security guard for AI assistants: each agent logs in with its own identity and gets only the permissions it needs.

> 🚧 In progress. See [Status](#status) for what works today.

## How it works

```mermaid
flowchart LR
    A["AI agent"]
    K["Keycloak<br/>one identity per agent"]
    G["AgentGuard gateway<br/>checks token and scope"]
    T["Tools<br/>customer lookup"]
    P[("PostgreSQL<br/>audit log")]

    A -->|"1 - get token"| K
    A -->|"2 - call"| G
    G -->|"fetches public keys"| K
    G -->|"3 - allowed"| T
    G -.->|"planned"| P
```

| Call to `/api/tools/customer-lookup` | Result |
|---|---|
| No token | `401` |
| Valid token without the scope `tool:customer.read` | `403` |
| Valid token with the scope | `200` |

## Status

**Working**
- One Keycloak client per agent (OAuth 2.0 client credentials, short-lived tokens)
- Issuer and audience validation, one scope per tool
- Security tests for the 401, 403 and 200 cases
- Keycloak realm as code, without secrets or signing keys in Git

**Next**
- Audit log of allowed and denied calls
- Tests with real tokens (expired, wrong audience), CI pipeline
- MCP tools, a real AI agent and a prompt-injection test

## Run it locally

Needs Docker and Java 25.

```bash
echo "SUPPORT_AGENT_SECRET='choose-a-long-random-value'" > .env
docker compose up -d
cd gateway && sh ./mvnw spring-boot:run
```

Get a token and call the gateway, from the project root in a second terminal (needs `jq`):

```bash
source .env
TOKEN=$(curl -s http://localhost:8080/realms/agentguard/protocol/openid-connect/token -d grant_type=client_credentials -d client_id=support-agent --data-urlencode "client_secret=$SUPPORT_AGENT_SECRET" | jq -r .access_token)
curl -H "Authorization: Bearer $TOKEN" http://localhost:8081/api/tools/customer-lookup
```

The Docker setup is for local development only.

## Stack

Java 25 · Spring Boot 4 · Spring Security 7 · Keycloak 26.8 · PostgreSQL 17 · Docker Compose
