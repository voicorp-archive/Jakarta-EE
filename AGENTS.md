# Project conventions

## Language

Communicate with the user in English, including progress updates, questions, and final responses. Polish source material does not change the chat language.

Write project documentation, code identifiers, comments, and primary UI text in English. Preserve the extracted course instructions in `Instructions/0.md` through `Instructions/8.md` in their original Polish for source fidelity; write any added notes or explanations in English.

## Domain references

Before changing the domain model, ownership rules, or terminology, read [THEME.md](THEME.md) for project scope and lab alignment, and [CONTEXT.md](CONTEXT.md) for the glossary.

## Lab states

Develop ahead on `main`. Before starting the next lab, preserve the completed, verified state on `lab/<number>`.

Before a demonstration or submission, tag the verified version as `lab-<number>-v<revision>`. Keep existing tags unchanged.

Keep each lab's commits limited to what that lab grades. Make ungraded improvements on `main` as separate commits after preserving `lab/<number>` and before starting the next lab's work.

Treat `lab/<number>` branches as frozen snapshots of what was demonstrated; do not change them afterwards. Apply professor-requested corrections on a new `lab/<number>-fixed` branch created from `lab/<number>`, tag it with the next `lab-<number>-v<revision>`, then merge it into `main` so the fixes reach later labs, adapting them in the merge as needed. Keep later lab features out of earlier lab branches.

Include startup instructions and reproducible test data in each lab state; use separate database files per lab.
