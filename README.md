# Feature flag manager

A Jakarta EE course project. See [THEME.md](THEME.md) for the domain and how it maps onto the labs.

## Lab 0: data model

The domain model lives in `src/main/java/featureflags/model`:

| Class | Role in the instructions | Fields (besides `id` and relationships) |
| --- | --- | --- |
| `Project` | Category | `name`, `description`, `createdOn: LocalDate`, `archived: boolean` |
| `FeatureFlag` | Item | `key`, `description`, `enabled: boolean`, `purpose: FlagPurpose`, `reviewOn: LocalDate` |
| `User` | User | `login`, `displayName`, `registeredOn: LocalDate`, `role: UserRole` |

Relationships: `Project` 1:N `FeatureFlag` N:1 `User`.

## Lab 1: servlets

Users (in memory) and their avatars (PNG files on disk), served by `UserServlet` and `AvatarServlet`.

### Running

```bash
mise run dev    # start Open Liberty in dev mode; redeploys on code changes, type q + Enter to stop
mise run run    # build and start in the foreground; Ctrl+C to stop
```

The first start downloads Open Liberty into `target/liberty`. Wait for `The defaultServer server is ready`; the API is then at `http://localhost:9080/api/users`. In the devcontainer, VS Code forwards port 9080 automatically.

Open [request.http](request.http) with the [REST Client](https://marketplace.visualstudio.com/items?itemName=humao.rest-client) extension (or IntelliJ IDEA) and click **Send Request** above each request. The comment above each request states the expected status code.

### API

| Method | URL | Success | Errors |
| --- | --- | --- | --- |
| `GET` | `/api/users` | 200 JSON | |
| `GET` | `/api/users/{id}` | 200 JSON | 404 |
| `DELETE` | `/api/users/{id}` | 204, also deletes the avatar | 404 |
| `GET` | `/api/avatars/{userId}` | 200 `image/png` | 404 user or avatar missing |
| `POST` | `/api/avatars/{userId}` | 201 + `Location` | 404 user missing, 409 avatar exists, 415 not `image/png` |
| `PUT` | `/api/avatars/{userId}` | 204 | 404 user or avatar missing, 415 |
| `DELETE` | `/api/avatars/{userId}` | 204 | 404 user or avatar missing |

Upload bodies are raw PNG bytes with `Content-Type: image/png`.

### Configuration and test data

The avatar directory is the `avatarDirectory` context parameter in [web.xml](src/main/webapp/WEB-INF/web.xml). Maven fills it in at build time from the `avatar.directory` property in [pom.xml](pom.xml), by default `.data/avatars` inside the project. Override it without editing any file with `mvn -Davatar.directory=/some/path liberty:run`. Avatars survive restarts; delete that directory to start clean.

On startup the application loads four users named after robots from Machinarium (`mayor`, `josef`, `berta`, `blackcap`). Their ids are derived from the login with `UUID.nameUUIDFromBytes`, so they are the same on every run and `request.http` keeps working. Sample images in [test-data/avatars](test-data/avatars) are unmodified Gravatar robohash images.

## Development environment

[mise.toml](mise.toml) pins Eclipse Temurin JDK 25 and Apache Maven 3.9.16 and defines the project tasks. The same commands work in the devcontainer and on your own machine.

- **Devcontainer:** open the folder in VS Code and choose *Reopen in Container*. mise and the pinned tools are installed when the container is created.
- **Own machine:** install [mise](https://mise.jdx.dev/getting-started.html), then run `mise trust && mise install` in the repository root.

| Command | What it does |
| --- | --- |
| `mise tasks` | List all tasks |
| `mise run dev` / `mise run run` | Start the application (see above) |
| `mise run check` | Show the Java and Maven versions in use |
| `mise run build` | Compile and package (`mvn package`) |
| `mise run clean` | Delete `target/` |

Every task is a plain Maven command, so `mvn package` etc. work too if you already have JDK 25 and Maven.

With mise activated in your shell (the devcontainer does this for you), `java` and `mvn` resolve to the pinned versions inside this directory. For an IDE outside the container, use the directories printed by `mise where java` and `mise where maven`.

## Project references

- [Theme and scope](THEME.md)
- [Domain glossary](CONTEXT.md)
- [Lab instructions](Instructions/0.md)
- [Course examples](Instructions/resources.md)
- [Agent conventions and lab snapshots](AGENTS.md)

## Repository hygiene

Keep generated builds in `target/` and local runtime data in `.data/`; both are ignored by Git. When submitting, zip the sources without `target/` and `.data/`.
