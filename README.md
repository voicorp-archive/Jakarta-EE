# Feature flag manager

A Jakarta EE course project. The repository currently contains the project documentation and development environment setup.

## Development environment

Install [mise](https://mise.jdx.dev/getting-started.html), then run these commands from the repository root:

```bash
mise trust
mise install
mise run check
```

[mise.toml](mise.toml) pins Eclipse Temurin JDK 25 and Apache Maven 3.9.16. Mise supplies `JAVA_HOME` and the tool paths when running its tasks or `mise exec` commands. These are project-specific versions; no global Java or Maven setting is required.

With mise activated in your shell, `java`, `javac`, and `mvn` use the project versions while you are in this directory. Without shell activation, use `mise exec -- <command>`, for example:

```bash
mise exec -- mvn -version
mise where java
```

Use the directory printed by `mise where java` as your IDE's project JDK. Configure the IDE's Maven installation from `mise where maven`, and its Maven runner to use the project JDK.

Java and Maven are enough to start lab 0. Later, Maven will download the pinned Open Liberty runtime and H2 dependency as part of the application setup. H2 will run inside the application server with separate local database files for each lab state. A separate database service is unnecessary.

## Project references

- [Theme and scope](THEME.md)
- [Domain glossary](CONTEXT.md)
- [Lab instructions](Instructions/0.md)
- [Course examples](Instructions/resources.md)
- [Agent conventions and lab snapshots](AGENTS.md)

## Repository hygiene

Keep generated builds in `target/` and local runtime data in `.data/`; both are ignored by Git. Lab implementations and snapshots will be added one verified stage at a time.
