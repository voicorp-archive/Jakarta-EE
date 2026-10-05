# Feature flag manager

A Jakarta EE course project. The repository contains the project documentation, development environment setup, and the lab 0 domain model.

## Development environment

Install [mise](https://mise.jdx.dev/getting-started.html), then run these commands from the repository root:

```bash
mise trust
mise install
mise run check
```

[mise.toml](mise.toml) pins Eclipse Temurin JDK 25, Apache Maven 3.9.16, Node.js 24, and Bruno CLI 4.2.0. Node.js runs the Bruno CLI. Mise supplies `JAVA_HOME` and the tool paths when running its tasks or `mise exec` commands. These are project-specific versions; no global Java or Maven setting is required.

With mise activated in your shell, `java`, `javac`, and `mvn` use the project versions while you are in this directory. Without shell activation, use `mise exec -- <command>`, for example:

```bash
mise exec -- mvn -version
mise where java
```

Use the directory printed by `mise where java` as your IDE's project JDK. Configure the IDE's Maven installation from `mise where maven`, and its Maven runner to use the project JDK.

Java and Maven are enough for lab 0. Later, Maven will download the pinned Open Liberty runtime and H2 dependency as part of the application setup. H2 will run inside the application server with separate local database files for each lab state. A separate database service is unnecessary.

## Lab 0: domain model

Lab 0 implements the initial data model in plain Java; it has no application server or HTTP endpoints yet. Build and test it from the repository root:

```bash
mise run build
```

The task runs `mvn -B verify`, which compiles the classes, runs the JUnit tests, and packages `target/feature-flag-manager-1.0-SNAPSHOT.jar`. Without mise tasks, run `mise exec -- mvn verify`.

| Class | Fields | Relationships |
| --- | --- | --- |
| [`Project`](src/main/java/pl/edu/pg/eti/kask/featureflags/project/entity/Project.java) | `name: String`, `description: String`, `createdOn: LocalDate`, `archived: boolean` | Has many flags |
| [`FeatureFlag`](src/main/java/pl/edu/pg/eti/kask/featureflags/flag/entity/FeatureFlag.java) | `key: String`, `description: String`, `enabled: boolean`, `purpose: FlagPurpose`, `reviewOn: LocalDate` | Belongs to one project and one owner |
| [`User`](src/main/java/pl/edu/pg/eti/kask/featureflags/user/entity/User.java) | `login: String`, `displayName: String`, `registeredOn: LocalDate`, `role: UserRole` | Owns many flags |

Each class also has a `UUID id`. [`FlagPurpose`](src/main/java/pl/edu/pg/eti/kask/featureflags/flag/entity/FlagPurpose.java) and [`UserRole`](src/main/java/pl/edu/pg/eti/kask/featureflags/user/entity/UserRole.java) are the enums. Together they form the required `Project` 1:N `FeatureFlag` N:1 `User` structure.

[Project Lombok](https://projectlombok.org/) generates accessors, constructors, builders, and `toString`, as in the course examples. `toString` skips relationship fields to avoid infinite recursion between both sides. `equals` and `hashCode` are written by hand: instances with the same assigned identifier are equal, an instance without an identifier is equal only to itself, and the hash code is constant for each class so it stays valid when an identifier is assigned later. [.mvn/jvm.config](.mvn/jvm.config) allows Lombok's `sun.misc.Unsafe` access under JDK 25, which otherwise prints deprecation warnings during compilation.

[ExampleScenario](src/test/java/pl/edu/pg/eti/kask/featureflags/ExampleScenario.java) provides reproducible test data: the THEME.md example with two projects, four users, and four flags with fixed identifiers. [DomainModelTest](src/test/java/pl/edu/pg/eti/kask/featureflags/DomainModelTest.java) uses it to check both sides of the relationships, `toString`, equality with and without identifiers, and default flag lists.

## VS Code and HTTP requests

Open this repository with the **AUI** profile:

```bash
code --profile AUI .
```

The local AUI profile has Java completion, debugging, JUnit, Maven, XML, Bruno, and REST Client support. Its Java runtime, Maven executable, and new Bash terminals use the mise installations. These machine-specific settings are stored in the profile, outside the repository. If the tool versions change, update the profile paths using `mise where java` and `mise where maven`.

Run `mise run check` in the terminal to print the installed Java, compiler, Maven, Node.js, and Bruno versions. The Maven view exposes the project's build goals, and the Testing view exposes its JUnit tests.

Use [Bruno for VS Code](https://docs.usebruno.com/vs-code-extension/overview) as the visual HTTP client. Click its icon in the Activity Bar, use **Open Collection** to select the repository's [bruno/](bruno/) directory, and select the **local** environment. Open **Server connectivity** from the Bruno sidebar and click **Send**. Edit `baseUrl` in the environment to change the server address. Requests, assertions, and test scripts are stored alongside the code and preserved in each lab snapshot.

Keep [request.http](request.http) as the standard request documentation required by lab 1. It remains runnable using **Send Request** or **Ctrl+Enter** in REST Client. Update both it and the Bruno collection when adding or changing demonstration requests.

The starter requests check server connectivity; application routes and their assertions will be added with the labs. No application server is implemented yet, so start one before sending a request. After the profile setup, run **Developer: Reload Window** and open a new terminal to load the extensions and environment.

Humans and agents can run the same Bruno collection from the terminal after starting the server:

```bash
mise run test:http
```

The task selects the `local` environment and runs every request in `bruno/`. Failed requests, assertions, or tests return a nonzero exit code. Agents use this CLI instead of VS Code. To test a different server address without changing the saved environment:

```bash
mise run test:http -- --env-var baseUrl=http://localhost:8081
```

## Project references

- [Theme and scope](THEME.md)
- [Domain glossary](CONTEXT.md)
- [Lab instructions](Instructions/0.md)
- [Lecture materials](Lectures/README.md)
- [Course examples](Instructions/resources.md)
- [Agent conventions and lab snapshots](AGENTS.md)

## Repository hygiene

Keep generated builds in `target/` and local runtime data in `.data/`; both are ignored by Git. Lab implementations and snapshots will be added one verified stage at a time.
