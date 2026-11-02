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

Users and their avatars (PNG files on disk), served by `UserServlet` and `AvatarServlet`. Since lab 2 users are stored in the database instead of memory; the API below is unchanged.

### Running

```bash
mise run dev        # start Open Liberty in dev mode; redeploys on code changes, type r + Enter to restart, q + Enter to stop
mise run dev:reset  # same, but first delete .data/ (database and avatars) to start from the test data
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

The avatar directory is the `avatarDirectory` context parameter in [web.xml](src/main/webapp/WEB-INF/web.xml). Maven fills it in at build time from the `avatar.directory` property in [pom.xml](pom.xml), by default `.data/avatars` inside the project. Override it without editing any file with `mvn -Davatar.directory=/some/path liberty:run`. Avatars survive restarts; `mise run dev:reset` deletes them.

On first startup the application loads four users named after robots from Machinarium (`mayor`, `josef`, `berta`, `blackcap`). Their ids are derived from the login with `UUID.nameUUIDFromBytes`, so they are the same on every run and `request.http` keeps working. Sample images in [test-data/avatars](test-data/avatars) are unmodified Gravatar robohash images.

## Lab 2: CDI and JPA

All managed objects are CDI beans (`@ApplicationScoped`) with injected dependencies: repositories in `repository`, services in `service`, and the test data loader `ApplicationInitializer`, which runs on `@Initialized(ApplicationScoped.class)`.

- **Persistence unit:** `featureflags` in [persistence.xml](src/main/resources/META-INF/persistence.xml), using the server's `jdbc/featureflags` data source. The container exposes its `EntityManager` as a CDI bean in `@TransactionScoped` scope; repositories `@Inject` it and services open transactions with `@Transactional`.
- **Database:** H2 embedded in Open Liberty, stored in the file `.data/lab-<number>/featureflags.mv.db`, a separate file for each lab (`liberty.var.databaseFile` in [pom.xml](pom.xml), used by [server.xml](src/main/liberty/config/server.xml)). Tables are created on first start.
- **Entities:** `User` (table `users`), `Project` (`projects`), and `FeatureFlag` (`feature_flags`). `FeatureFlag` has a unidirectional `@ManyToOne` to its `Project`; the user/flag relationship is omitted at this stage. Deleting a project deletes its flags first.
- **Projects and flags:** `ProjectService` and `FeatureFlagService` provide find, create, update, and delete. There are no controllers for them yet; on every start `ApplicationInitializer` logs each project with its flags (found through `FeatureFlagService.findAllByProject`), for example:

```
Project Online store:
  new-checkout enabled=true purpose=RELEASE
  product-search enabled=false purpose=OPERATIONAL
Project Customer portal:
  new-profile enabled=false purpose=RELEASE
  new-dashboard enabled=true purpose=RELEASE
```

Test data (four users, two projects, four flags) is inserted only when the `users` table is empty, so changes made through the API survive restarts. Stop the server and run `mise run dev:reset` to start over. The last request in [request.http](request.http) demonstrates this: it deletes a user, and after a restart the user is still gone.

## Lab 3: JSF

A JSF panel for projects (categories) and their flags (items). Start the server as above and open `http://localhost:9080/`, which shows the project list.

| Page | Bean | What it does |
| --- | --- | --- |
| `project/project_list.xhtml` | `ProjectList` (`@RequestScoped`) | All projects; deleting a project also deletes its flags |
| `project/project_view.xhtml?id=…` | `ProjectView` (`@ViewScoped`) | Project details and its flags (loaded with a separate query); links to each flag, its edit form and the new flag form; deleting a flag |
| `flag/flag_view.xhtml?id=…` | `FlagView` (`@ViewScoped`) | All fields of one flag |
| `flag/flag_create.xhtml` | `FlagCreate` (`@ViewScoped`) | Form for a new flag |
| `flag/flag_edit.xhtml?id=…` | `FlagEdit` (`@ViewScoped`) | Form for an existing flag |

- **Template:** every page uses [main.xhtml](src/main/webapp/WEB-INF/template/main.xhtml) with the header (logo), navigation, page information and footer. Static files are JSF resources in `src/main/webapp/resources`.
- **Form:** the create and edit pages share [flag_form.xhtml](src/main/webapp/WEB-INF/include/flag_form.xhtml). The project is chosen from a drop-down list; `ProjectConverter` (`@FacesConverter(forClass = Project.class, managed = true)`) converts between a `Project` and its id.
- **Not found:** a missing or unknown `id` returns 404.

## Lab 4: JAX-RS

A REST API for projects (categories) and their flags (items), built with JAX-RS. `RestApplication` activates it under `/api`; the user and avatar servlets from lab 1 keep their own, more specific paths. Following the lecture, `PUT` with a client-chosen id creates a resource and `PATCH` changes only the fields sent in the body.

| Method | URL | Success | Errors |
| --- | --- | --- | --- |
| `GET` | `/api/projects` | 200 JSON, projects without flags | |
| `GET` | `/api/projects/{id}` | 200 JSON | 404 |
| `PUT` | `/api/projects/{id}` | 201 + `Location` | 409 id exists |
| `PATCH` | `/api/projects/{id}` | 204 | 404 |
| `DELETE` | `/api/projects/{id}` | 204, also deletes its flags | 404 |
| `GET` | `/api/projects/{projectId}/flags` | 200 JSON | 404 project missing |
| `GET` | `/api/projects/{projectId}/flags/{id}` | 200 JSON | 404 project missing or flag not in it |
| `PUT` | `/api/projects/{projectId}/flags/{id}` | 201 + `Location` | 404 project missing, 409 id exists |
| `PATCH` | `/api/projects/{projectId}/flags/{id}` | 204 | 404 |
| `DELETE` | `/api/projects/{projectId}/flags/{id}` | 204 | 404 |

- **Controllers:** `ProjectController` and `FlagController` in `controller`, `@RequestScoped` CDI beans that only translate between HTTP and the services.
- **DTOs:** requests and responses are records in `dto` (`Get…Response`, `Put…Request`, `Patch…Request`). Flag DTOs have no project field: the project always comes from the URL.
- **Status codes:** services throw the built-in `NotFoundException` for 404 and `ClientErrorException` for 409, and `JsonbExceptionMapper` turns unreadable JSON into 400. `@NotNull` on the request body rejects a JSON `null` with 400. A malformed id in the URL is a 404, an unsupported method 405, and a body that is not JSON 415.

The new requests are at the end of [request.http](request.http).

## Development environment

[mise.toml](mise.toml) pins Eclipse Temurin JDK 25 and Apache Maven 3.9.16 and defines the project tasks. The same commands work in the devcontainer and on your own machine.

- **Devcontainer:** open the folder in VS Code and choose *Reopen in Container*. mise and the pinned tools are installed when the container is created.
- **Own machine:** install [mise](https://mise.jdx.dev/getting-started.html), then run `mise trust && mise install` in the repository root.

| Command | What it does |
| --- | --- |
| `mise tasks` | List all tasks |
| `mise run dev` / `mise run run` | Start the application (see above) |
| `mise run dev:reset` | Delete `.data/` and start dev mode with fresh test data |
| `mise run check` | Show the Java and Maven versions in use |
| `mise run build` | Compile and package (`mvn package`) |
| `mise run clean` | Delete `target/` |
| `mise run db` | Open the H2 database console |
| `mise run rip` | Temporarily delete the files only the AI assistant uses (`AGENTS.md`, `CONTEXT.md`, `THEME.md`, `README.md`, `Instructions/`) and strip the task descriptions and the `rip` task itself from `mise.toml`; bring them back with Git |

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
