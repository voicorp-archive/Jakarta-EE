# Project conventions

## Language

Communicate with the user in English, including progress updates, questions, and final responses. Polish source material does not change the chat language.

Write project documentation, code identifiers, comments, and primary UI text in English. Preserve extracted course instructions in `Instructions/0.md` through `Instructions/8.md` and lecture Markdown files under `Lectures/` in their original language for source fidelity; write any added notes or explanations in English.

## Human editor

VS Code is the user's editor. Agents must not open its windows or use it to edit files, build, test, or debug; use terminal tools instead. Modify its profiles, settings, or extensions only when the user explicitly requests VS Code configuration.

Keep project tasks in `mise.toml`; do not add VS Code tasks.

## Domain references

Before changing the domain model, ownership rules, or terminology, read [THEME.md](THEME.md) for project scope and lab alignment, and [CONTEXT.md](CONTEXT.md) for the glossary.

For Jakarta EE implementation guidance, consult the relevant lecture via [Lectures/README.md](Lectures/README.md). Lab instructions define assignment requirements; lectures provide supporting material.

## Lab states

Develop ahead on `main`. Before starting the next lab, preserve the completed, verified state on `lab/<number>`.

Before a demonstration or submission, tag the verified version as `lab-<number>-v<revision>`. Keep existing tags unchanged.

Apply professor-requested corrections on the corresponding lab branch, then carry relevant fixes forward to later lab branches and `main`, adapting them as needed. Keep later lab features out of earlier lab branches.

Include startup instructions and reproducible test data in each lab state; use separate database files per lab.
