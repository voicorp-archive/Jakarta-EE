# Feature flag manager

A Jakarta EE course project. See [THEME.md](THEME.md) for the domain and how it maps onto the labs.

## Lab 0: data model

The domain model lives in `src/main/java/pl/edu/pg/eti/kask/featureflags/model`:

| Class | Role in the instructions | Fields (besides `id` and relationships) |
| --- | --- | --- |
| `Project` | Category | `name`, `description`, `createdOn: LocalDate`, `archived: boolean` |
| `FeatureFlag` | Item | `key`, `description`, `enabled: boolean`, `purpose: FlagPurpose`, `reviewOn: LocalDate` |
| `User` | User | `login`, `displayName`, `registeredOn: LocalDate`, `role: UserRole` |

Relationships: `Project` 1:N `FeatureFlag` N:1 `User`.

## Development environment

[mise.toml](mise.toml) pins Eclipse Temurin JDK 25 and Apache Maven 3.9.16 and defines the project tasks. The same commands work in the devcontainer and on your own machine.

- **Devcontainer:** open the folder in VS Code and choose *Reopen in Container*. mise and the pinned tools are installed when the container is created.
- **Own machine:** install [mise](https://mise.jdx.dev/getting-started.html), then run `mise trust && mise install` in the repository root.

| Command | What it does |
| --- | --- |
| `mise tasks` | List all tasks |
| `mise run check` | Show the Java and Maven versions in use |
| `mise run build` | Compile, test, and package (`mvn verify`) |
| `mise run test` | Run unit tests |
| `mise run clean` | Delete `target/` |

Every task is a plain Maven command, so `mvn verify` etc. work too if you already have JDK 25 and Maven.

With mise activated in your shell (the devcontainer does this for you), `java` and `mvn` resolve to the pinned versions inside this directory. For an IDE outside the container, use the directories printed by `mise where java` and `mise where maven`.

## Project references

- [Theme and scope](THEME.md)
- [Domain glossary](CONTEXT.md)
- [Lab instructions](Instructions/0.md)
- [Course examples](Instructions/resources.md)
- [Agent conventions and lab snapshots](AGENTS.md)

## Repository hygiene

Keep generated builds in `target/` and local runtime data in `.data/`; both are ignored by Git. When submitting, zip the sources without `target/` and `.data/`.
