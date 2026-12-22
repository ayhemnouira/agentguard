# AgentGuard

Security gateway that controls what AI agents are allowed to do.
Stack: Java 25, Spring Boot 4, Spring Security 7 (OAuth2 resource server),
Keycloak 26.8, PostgreSQL 17, Liquibase, Testcontainers, Docker Compose.
Current phase: v1 = secured API, scope checks, audit log, security tests, CI.

## How to work with me (I'm learning, and I must explain this in interviews)
- Before writing code, explain the plan in 3-5 lines and wait for my OK.
- Small steps: one endpoint / one config / one test at a time.
- When I say "let me try", give me the idea only; then review what I wrote.
- After each change: 2 lines on what it does and why.
- Never write a whole feature in one go. Never commit for me.
- Follow official docs (Keycloak 26.8, Spring Boot 4, Spring Security 7); name the page when relevant.
## Progress
- Done: Docker Compose (Postgres 17, Keycloak 26.8), realm `agentguard`,
  confidential client `support-agent` (client credentials, service account),
  audience mapper adds `agentguard-api` to `aud`.
- Next: remove default roles/scopes from support-agent; create Spring Boot 4
  app in `gateway/` (Java 25) as OAuth2 resource server with issuer + audience
  validation; `/api/whoami` endpoint; then tool scopes + audit log.