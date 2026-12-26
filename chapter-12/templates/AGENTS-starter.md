# <Project> - rules for AI assistants
- Java 25, Spring Boot 4, Maven, MySQL 8.4, React + TypeScript. No other libraries without asking.
- Packages com.<project>.<feature>.<layer>. Services are plain Java, built in config/ServiceConfig.
- Time from an injected Clock. Rule violations throw BusinessRuleException.
- A feature starts with acceptance criteria from docs/PRD.md and a failing test. Never weaken a test.
- Never log passwords, tokens or personal data. Secrets only from environment variables.
- Only use packages, actions and image tags you checked exist.
- Before "done": mvn verify, npm run lint, npm test, npm run build. Commit each green step.
