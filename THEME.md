# Project theme: feature flag manager

## Application purpose

The application manages feature flags assigned to projects. Its panel lets users browse, create, edit, enable, disable, and delete flags. For example, `new-checkout` represents the state of a new checkout flow in the "Online store" project.

The core scope is managing flag definitions and their state. Integration with an external application that actually reads a flag and changes its behavior remains an optional extension after completing the labs.

This document records the chosen theme and project decisions. [CONTEXT.md](CONTEXT.md) defines the terms used in the model, code, and interface. The files in [Instructions](Instructions/0.md) specify each lab's requirements and grading. When they differ from this document, adjust the project assumptions to the current lab instructions.

## Data model

| Role in the instructions | Project entity | Core fields and proposed Java types |
| --- | --- | --- |
| Category | `Project` | `name: String`, `description: String`, `createdOn: LocalDate`, `archived: boolean` |
| Item | `FeatureFlag` | `key: String`, `description: String`, `enabled: boolean`, `purpose: FlagPurpose`, `reviewOn: LocalDate` |
| User | `User` | `login: String`, `displayName: String`, `registeredOn: LocalDate`, `role: UserRole` |

Each entity also has a `UUID` identifier. Identifiers and relationship fields do not count toward the three-field minimum required by [lab 0](Instructions/0.md). Each entity above has at least three fields with at least three distinct types. The model includes both dates and enums.

`UserRole` has the values `ADMIN` and `USER`. The glossary defines the `FlagPurpose` values.

The target relationships match the structure in the instructions:

```mermaid
erDiagram
    Project ||--o{ FeatureFlag : contains
    User ||--o{ FeatureFlag : owns
```

A project or user can have zero or more flags. Each flag belongs to exactly one project and one owner. Projects provide shared categories for flags belonging to different users.

## Flag and project behavior

`enabled` is the switch's only state. `purpose` describes why the flag exists, and `reviewOn` is an optional review date. The review date and a project's archived status are organizational metadata; setting them does not automatically change flag states.

A flag key is required and unique within its project. Different projects may contain flags with the same key. Keys use lowercase letters, digits, and hyphens, such as `new-checkout`. Implement detailed validation at the lab stage that requires it.

Deleting a project also deletes all its flags, regardless of their owners, as required by the labs' category deletion behavior. Users remain in the system.

The JSF form lets users select a flag's project, as required by [lab 3](Instructions/3.md). In REST, the project comes from the resource path, such as `/projects/{projectId}/flags/{flagId}`, rather than the request body, as required by [lab 4](Instructions/4.md).

## Ownership and permissions

A flag's owner manages its definition and state. People receiving a feature in an external application are outside this model.

The following rules are the proposed direction for the security stage. They follow [lab 6](Instructions/6.md) for REST and [lab 7](Instructions/7.md) for JSF views.

| Operation | Regular user | Administrator |
| --- | --- | --- |
| Browse projects | All projects | All projects |
| Create, edit, and delete projects | No access | Allowed |
| Browse, edit, and delete flags | Own flags | Flags belonging to all owners |
| Create flags | In an existing project, assigning themselves as owner | In an existing project, assigning themselves as owner by default |

Once authentication is introduced, business logic assigns a new flag's owner from the authenticated user. The client cannot freely set the owner field. Access through a direct resource URL follows the same rules as access through a list.

Registration, required by [lab 6](Instructions/6.md) as an unsecured REST service, creates an account with the `USER` role. It does not let users grant themselves administrator access.

Multiple regular users jointly managing one flag is outside the core scope. Administrators oversee flags belonging to different owners.

## Progression through the labs

| Stage | Application to this project |
| --- | --- |
| [0](Instructions/0.md) | `Project`, `FeatureFlag`, and `User` classes, dates, enums, and initial relationships. |
| [1](Instructions/1.md) | Users and avatars handled by servlets. At least four test users. |
| [2](Instructions/2.md) | CDI, file-backed H2, and JPA. A unidirectional project/flag relationship; the flag/user relationship is omitted from persistence mapping at this stage. |
| [3](Instructions/3.md) | JSF panel with projects, flag lists, details, and forms. Fetch a project's flag list through a separate query. |
| [4](Instructions/4.md) | REST for projects and flags, with flag resource paths nested under a project. Users and avatars also moved from servlets to JAX-RS, with the avatar nested under its user. |
| [5](Instructions/5.md) | Bidirectional relationships, deletion of flags with their project, and association of flags with owners. Obtain the flag list through the project. |
| [6](Instructions/6.md) | A flag/user relationship, unsecured REST registration, a separate OIDC identity provider project using the same database, JWT authentication, and role and ownership authorization. Only REST calls are checked. |
| [7](Instructions/7.md) | JSF login through OpenID with the lab 6 provider, view-layer role and ownership checks, the signed-in user in the header, two languages chosen from browser headers (including the header image), AJAX deletion of projects and flags, a logging interceptor for flag changes, and a chat view between panel users (AJAX sending, WebSocket delivery, CDI events). Only JSF views are checked. |
| [8](Instructions/8.md) | Optimistic locking for flags with the version shown in the list and conflicts handled in the edit view, automatic creation and update timestamps, Criteria API in place of JPQL, dynamic AND filtering of the flag list over all fields, and Bean Validation with a custom validator. Only JSF views are checked. |

Labs 1-5 defer security until the appropriate stage. Labs 2-4 explicitly omit the item/user relationship as instructed. The target model provides a reference while implementation follows the sequence required by the course.

[PG GitLab materials](Instructions/resources.md) provide implementation examples.

## Example scenario

An administrator creates the "Online store" and "Customer portal" projects. Test data includes the administrator, Alice, Bob, and Carol, providing the four users required by lab 1.

Alice owns `new-checkout`, and Bob owns `product-search` in "Online store". In "Customer portal", Alice owns `new-profile`, and Carol owns `new-dashboard`. This shows that a project can contain flags belonging to different owners, and an owner can have flags in different projects.

Once security is implemented, Alice sees both projects and her own flags. The administrator sees all flags. Disabling `new-checkout` changes its stored state. Deleting "Online store" also deletes Alice's and Bob's flags in that project.

If the updated instructions retain optimistic locking, a useful conflict example is the owner and administrator editing the same flag concurrently. The user receives a conflict notification and access to both their unsaved version and the current data.

## Core scope boundaries

The core project includes projects, Boolean flags, owners, and the functions required by each lab. Separate `dev` and `prod` environments, targeting rules, percentage rollouts, SDKs, and integrations with external applications are optional extensions. The chosen theme is complete without them.
