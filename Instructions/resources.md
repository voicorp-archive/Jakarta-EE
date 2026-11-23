# Course materials on PG GitLab

[Jakarta EE Tools and Applications](https://git.pg.edu.pl/jakarta-ee) is a public group on Gdańsk University of Technology's GitLab. Its description identifies it as the group for this course's materials.

Last verified: November 23, 2026. The group still contains only the three repositories below.

## Repositories

| Repository | Contents and use |
| --- | --- |
| [Learning Materials](https://git.pg.edu.pl/jakarta-ee/learning-materials) | Lecture materials in Markdown, one folder per lecture (see [Lectures](#lectures)), with a [topic index](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/Narz%C4%99dzia%20i%20Aplikacje%20Jakarta%20EE.md). Lecture numbering differs from our lab numbering. |
| [Simple RPG](https://git.pg.edu.pl/jakarta-ee/simple-rpg) | The current example application, developed incrementally on separate branches (see [Simple RPG branches](#simple-rpg-branches)). Since `jakarta-ee-security` it also contains `simple-rpg-auth`, the Spring Boot OIDC provider. Read the module README on the selected branch for requirements and startup instructions. |
| [Simple RPG Legacy](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy) | Older examples also covering REST, JPA, EJB, and security. Its [README](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/blob/master/README.md) lists Java 17 and Jakarta EE 10. The README table abbreviates branch names, so the links below use names verified in the repository. |

## Lectures

Lectures are in Polish. A last-change date before this academic year (2026/27) means the lecture has not been revised for it yet.

| Lecture | Topics | Our labs | Last changed |
| --- | --- | --- | --- |
| [01 Platforma Jakarta EE](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/01%20Platforma%20Jakarta%20EE/01%20Platforma%20Jakarta%20EE.md) | Platform, containers, layers, packaging | — | 2026-10-02 |
| [02 Jakarta Servlet](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/02%20Jakarta%20Servlet/02%20Jakarta%20Servlet.md) | Servlets | 1 | 2026-10-02 |
| [03 Jakarta Contexts and Dependency Injection](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/03%20Jakarta%20Contexts%20and%20Dependency%20Injection/03%20Jakarta%20Contexts%20and%20Dependency%20Injection.md) | CDI basics | 2 | 2026-10-02 |
| [04 Jakarta Persistence](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/04%20Jakarta%20Persistence/04%20Jakarta%20Persistence.md) | JPA basics and relationships | 2, 5 | 2026-10-02 |
| [05 Jakarta Faces](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/05%20Jakarta%20Faces/05%20Jakarta%20Faces.md) | JSF basics | 3 | 2026-10-02 |
| [06 Jakarta RESTful Web Services](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/06%20Jakarta%20RESTful%20Web%20Services/06%20Jakarta%20RESTful%20Web%20Services.md) | REST basics | 4 | 2026-10-02 |
| [07 Jakarta Enterprise Beans](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/07%20Jakarta%20Enterprise%20Beans/07%20Jakarta%20Enterprise%20Beans.md) | EJB | — | 2024-03-11 |
| [08 Uwierzytelnianie i Autoryzacja](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/08%20Uwierzytelnianie%20i%20Autoryzacja/08%20Uwierzytelnianie%20i%20Autoryzacja.md) | Access control, identity stores, OAuth 2 flows, JWT, authorization server, form and custom login, role checks | 6, 7 | 2026-10-23 |
| [09 Context and Dependency Injection](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/09%20Context%20and%20Dependency%20Injection/09%20Context%20and%20Dependency%20Injection.md) | Qualifiers, alternatives, producers, events, interceptors | 7 | 2024-03-11 |
| [10 Jakarta Faces - Zagadnienia Zaawansowane](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/10%20Jakarta%20Faces%20-%20Zagadnienia%20Zaawansowane/10%20Jakarta%20Faces%20-%20Zagadnienia%20Zaawansowane.md) | WebSocket, AJAX and partial processing, i18n, resource and message bundles, localized resources | 7 | 2024-03-11 |
| [11 Jakarta Persistence - Zagadnienia Zaawansowane](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/11%20Jakarta%20Persistence%20-%20Zagadnienia%20Zaawansowane/11%20Jakarta%20Persistence%20-%20Zagadnienia%20Zaawansowane.md) | Inheritance, versioning, optimistic and pessimistic locking, isolation, Criteria API and metamodel, SQL logging | 8 | 2024-03-11 |
| [12 Bean Validation](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/12%20Bean%20Validation/12%20Bean%20Validation.md) | Built-in and custom constraints, groups, use in JSF and JAX-RS | 8 | 2024-02-26 |
| [13 Jakarta RESTful Web Services - Zagadnienia Zaawansowane](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/13%20Jakarta%20RESTful%20Web%20Services%20-%20Zagadnienia%20Zaawansowane/13%20Jakarta%20RESTful%20Web%20Services%20-%20Zagadnienia%20Zaawansowane.md) | Advanced REST | — | 2026-11-13 |
| [14 Enterprise Java Beans - Zagadnienia Zaawansowane](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/14%20Enterprise%20Java%20Beans%20-%20Zagadnienia%20Zaawansowane/14%20Enterprise%20Java%20Beans%20-%20Zagadnienia%20Zaawansowane.md) | Advanced EJB, messaging | — | 2024-03-11 |
| [15 Jakarta Server Pages](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/15%20Jakarta%20Server%20Pages/15%20Jakarta%20Server%20Pages.md) | JSP | — | 2024-03-11 |
| [16 TypeScript](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/16%20TypeScript/16%20TypeScript.md) | TypeScript | — | 2024-03-11 |
| [17 Angular](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/17%20Angular/17%20Angular.md) | Angular | — | 2024-03-11 |
| [18 Angular - Reactive Forms](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/18%20Angular%20-%20Reactive%20Forms/18%20Angular%20-%20Reactive%20Forms.md) | Angular reactive forms | — | 2024-03-11 |
| [19 Angular - Material Design](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/19%20Angular%20-%20Material%20Design/19%20Angular%20-%20Material%20Design.md) | Angular Material | — | 2024-03-11 |

## Simple RPG branches

Each branch builds on the one before it. The README on `master` lists only the first seven; the rest come from each branch's `CHANGELOG.md`, which lists what that branch adds on top of its predecessors.

| Branch | Based on | Adds |
| --- | --- | --- |
| [jakarta-ee-servlet](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-servlet) | master | Servlets |
| [jakarta-ee-cdi](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi) | jakarta-ee-servlet | CDI |
| [jakarta-ee-jsf](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf) | jakarta-ee-cdi | JSF |
| [jakarta-ee-jax-rs](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jax-rs) | jakarta-ee-jsf | REST |
| [jakarta-ee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jpa) | jakarta-ee-jax-rs | JPA |
| [jakarta-ee-ejb](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-ejb) | jakarta-ee-jpa | EJB |
| [jakarta-ee-security](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-security) | jakarta-ee-ejb | Jakarta Security, JWT, `simple-rpg-auth` OIDC provider |
| [jakarta-ee-cdi-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi-2) | jakarta-ee-security | CDI qualifiers, producers, alternatives, events, authorization interceptors |
| [jakarta-ee-security-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-security-2) | jakarta-ee-cdi-2 | Several authentication mechanisms at once: BASIC for servlets, JWT for REST, form and OpenID Connect for views |
| [jakarta-ee-jsf-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf-2) | jakarta-ee-security-2 | English and Polish, localized images, AJAX deletion, WebSocket push driven by CDI events |
| [jakarta-ee-jpa-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jpa-2) | jakarta-ee-jsf-2 | Optimistic locking, audit dates, conflict handling, inheritance, Criteria API, N+1, isolation |
| [jakarta-ee-bv](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-bv) | jakarta-ee-jpa-2 | Bean Validation, custom constraint, messages in forms and REST |
| [jakarta-ee-jax-rs-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jax-rs-2) | jakarta-ee-bv | PATCH, HAL, pagination, exception mappers |
| [jakarta-ee-ejb-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-ejb-2) | jakarta-ee-jax-rs-2 | Timers, asynchronous methods, JMS, message-driven beans |
| [jakarta-ee-jsp](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsp) | jakarta-ee-ejb-2 | JSP views with JSTL |

[Simple RPG Legacy](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy) has branches `jakartaee-servlet`, `jakartaee-cdi`, `jakartaee-cdi-2`, `jakartaee-cdi--security`, `jakartaee-jsf`, `jakartaee-jsf-2`, `jakartaee-jax-rs`, `jakartaee-jax-rs-2`, `jakartaee-jpa`, `jakartaee-jpa-2`, `jakartaee-ejb`, `jakartaee-ejb-2`, `jakartaee-ejb--security`, `jakartaee-bv`, and three Angular branches. Use it only where the current repository has no example.

## Relationship to our labs

The following table matches supporting examples to lab topics. Use the lab instructions themselves for assignment requirements.

| Local instructions | Topic | Example branches |
| --- | --- | --- |
| [1.md](1.md) | Servlet | Simple RPG: [jakarta-ee-servlet](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-servlet) |
| [2.md](2.md) | CDI and JPA basics | Simple RPG: [jakarta-ee-cdi](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi). Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) as an additional JPA example. |
| [3.md](3.md) | JSF | Simple RPG: [jakarta-ee-jsf](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf) |
| [4.md](4.md) | REST | Simple RPG: [jakarta-ee-jax-rs](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jax-rs). Legacy: [jakartaee-jax-rs](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jax-rs) as an older example. |
| [5.md](5.md) | JPA and entity relationships | Simple RPG: [jakarta-ee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jpa). Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) and [jakartaee-jpa-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa-2) |
| [6.md](6.md) | Security, OIDC identity provider, and JWT | Simple RPG: [jakarta-ee-security](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-security), including the `simple-rpg-auth` provider module |
| [7.md](7.md) | Faces and CDI: OpenID login, view security, localization, AJAX, interceptors, events, and push | Simple RPG: [jakarta-ee-cdi-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi-2) (interceptors, CDI events), [jakarta-ee-security-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-security-2) (OpenID Connect for views), and [jakarta-ee-jsf-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf-2) (English and Polish, localized images, AJAX deletion, WebSocket push through CDI events) |
| [8.md](8.md) | Optimistic locking, auditing, Criteria API, and Bean Validation | Simple RPG: [jakarta-ee-jpa-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jpa-2) (version, creation and modification dates, conflict handling in views, Criteria API) and [jakarta-ee-bv](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-bv) (constraints, custom validator, messages in forms) |

Example branches extend the application incrementally. `master` contains general information, so browse code on the branch matching the topic. The [Simple RPG README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/master/README.md) describes this organization. Its branch table lists only the first round. The second round continues from `jakarta-ee-security` in the order `jakarta-ee-cdi-2`, `jakarta-ee-security-2`, `jakarta-ee-jsf-2`, `jakarta-ee-jpa-2`, `jakarta-ee-bv`, `jakarta-ee-jax-rs-2`, `jakarta-ee-ejb-2`, as each branch's `CHANGELOG.md` shows.

Check each example's requirements before running it. For instance, the [Simple RPG EE module README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/jakarta-ee-servlet/simple-rpg-ee/README.md) lists JDK 25, Jakarta EE 11, Maven 3.8, and startup through `mvn liberty:run`.

## Instruction status

The local instructions, `0.md` through `8.md`, describe assignment scope and grading. GitLab materials help explain implementation, but do not establish the current assessment requirements. Repository modification dates do not establish those requirements either.

Legacy examples and lecture materials do not replace the assignments from the instructor.
