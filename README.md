# rest-api-demo-migration — status após migração para Quarkus

Este repositório contém uma aplicação originalmente em Spring Boot que foi parcialmente migrada para Quarkus. O README foi atualizado para explicar a nova estrutura, como rodar em modo de desenvolvimento e onde estão os artefatos e documentos de migração.

## Estrutura importante (resumida)
- `pom.xml` — POM do módulo Quarkus (raiz do repositório agora aponta para o módulo convertido).
- `src/main/java/...` — código fonte Java (moved from legacy `main` folder).
- `src/main/resources/application.properties` — configuração Quarkus/H2 para dev.
- `src/test/java/...` — testes de integração adicionados (`ClientResourceIT`).
- `.github/agents/MIGRACAO_QUARKUS_AGENT.md` — agente de migração com playbook e lições aprendidas.
- `MIGRATION_REPORT.md` — relatório gerado da migração do feature `Client`.

## Como rodar em modo dev (Quarkus)
1. Iniciar Quarkus em modo dev na porta 8081:

```bash
mvn -f pom.xml quarkus:dev -Dquarkus.http.port=8081
```

2. Endpoints úteis durante desenvolvimento:
  - API: `http://localhost:8081/demo/v1/client`
  - OpenAPI: `http://localhost:8081/q/openapi`
  - Dev UI: `http://localhost:8081/q/dev-ui`

## Rodar testes (integração)

```bash
mvn -f pom.xml test
```

O projeto inclui um teste de integração `ClientResourceIT` que usa `QuarkusTest` + RestAssured.

## Observações sobre a migração
- As fontes foram movidas de `main/java` para `src/main/java` para obedecer ao padrão Maven.
- OpenAPI generation was used during migration but was disabled for controller generation to avoid duplicate endpoints; prefer `modelsOnly` or `interfaceOnly` if you re-enable codegen.
- See `MIGRATION_REPORT.md` and `.github/agents/MIGRACAO_QUARKUS_AGENT.md` for details and recommended next steps.

## Próximos passos sugeridos
- Reavaliar estratégia de geração OpenAPI (models-only) ou manter recursos manuais.
- Adicionar cobertura de testes e CI pipeline.

---
Arquivo atualizado automaticamente: 2026-02-17
