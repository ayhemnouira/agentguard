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
- Done: Docker Compose (Postgres 17 on 5433, Keycloak 26.8 on 8080, localhost only).
- Done: realm as code in `keycloak/agentguard-realm.json`, imported at startup.
  It is skipped if the realm exists, so recreate the container after editing it.
  Client secret comes from `.env` (not in Git).
- Done: client `support-agent` (client credentials, audience `agentguard-api`,
  no default roles, scope `tool:customer.read`).
- Done: Spring Boot app in `gateway/` (port 8081): issuer + audience config,
  `/api/whoami`, `/api/tools/customer-lookup` (needs `tool:customer.read`).
- In progress: `SecurityRulesTest` (401 / 403 / 200).
- Next: audit log (Liquibase + Postgres, allowed and denied calls); Testcontainers
  tests with real tokens (expired, wrong audience); GitHub Actions (build, tests,
  Trivy, secret detection); README with diagram and badge.
- Later: `tool:customer.delete`, remove unused optional scopes from `support-agent`.
