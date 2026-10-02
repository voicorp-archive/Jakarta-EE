# Course materials on PG GitLab

[Jakarta EE Tools and Applications](https://git.pg.edu.pl/jakarta-ee) is a public group on Gdańsk University of Technology's GitLab. Its description identifies it as the group for this course's materials.

Last verified: October 3, 2026.

## Repositories

| Repository | Contents and use |
| --- | --- |
| [Learning Materials](https://git.pg.edu.pl/jakarta-ee/learning-materials) | Lecture materials in Markdown. The [topic index](https://git.pg.edu.pl/jakarta-ee/learning-materials/-/blob/master/Narz%C4%99dzia%20i%20Aplikacje%20Jakarta%20EE.md) links to Servlet, CDI, JPA, JSF, REST, EJB, security, and Bean Validation, among other topics. Lecture topic numbering differs from our lab numbering. |
| [Simple RPG](https://git.pg.edu.pl/jakarta-ee/simple-rpg) | An example application developed incrementally on separate branches. Its [README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/master/README.md) describes `jakarta-ee-servlet`, `jakarta-ee-cdi`, and `jakarta-ee-jsf`. Read the module README on the selected branch for requirements and startup instructions. |
| [Simple RPG Legacy](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy) | Older examples also covering REST, JPA, EJB, and security. Its [README](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/blob/master/README.md) lists Java 17 and Jakarta EE 10. The README table abbreviates branch names, so the links below use names verified in the repository. |

## Relationship to our labs

The following table matches supporting examples to lab topics. Use the lab instructions themselves for assignment requirements.

| Local instructions | Topic | Example branches |
| --- | --- | --- |
| [1.md](1.md) | Servlet | Simple RPG: [jakarta-ee-servlet](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-servlet) |
| [2.md](2.md) | CDI and JPA basics | Simple RPG: [jakarta-ee-cdi](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-cdi). Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) as an additional JPA example. |
| [3.md](3.md) | JSF | Simple RPG: [jakarta-ee-jsf](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/tree/jakarta-ee-jsf) |
| [4.md](4.md) | REST | Legacy: [jakartaee-jax-rs](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jax-rs) |
| [5.md](5.md) | JPA and entity relationships | Legacy: [jakartaee-jpa](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa) and [jakartaee-jpa-2](https://git.pg.edu.pl/jakarta-ee/simple-rpg-legacy/-/tree/jakartaee-jpa-2) |

Example branches extend the application incrementally. `master` contains general information, so browse code on the branch matching the topic. The [Simple RPG README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/master/README.md) describes this organization.

Check each example's requirements before running it. For instance, the [Simple RPG EE module README](https://git.pg.edu.pl/jakarta-ee/simple-rpg/-/blob/jakarta-ee-servlet/simple-rpg-ee/README.md) lists JDK 25, Jakarta EE 11, Maven 3.8, and startup through `mvn liberty:run`.

## Instruction status

The local instructions, `0.md` through `8.md`, describe assignment scope and grading. GitLab materials help explain implementation, but do not establish the current assessment requirements. Repository modification dates do not establish those requirements either.

According to the information supplied with this instruction set, [6.md](6.md), [7.md](7.md), and [8.md](8.md) have not yet been updated and are mostly outdated. Some topics may overlap with the new instructions. Legacy examples and lecture materials do not replace updated assignments from the instructor.
