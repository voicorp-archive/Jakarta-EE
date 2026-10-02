# Feature flag manager

The application's domain glossary. [THEME.md](THEME.md) describes the project scope and its relationship to the labs.

## Terms

**Project**: An application or product whose flags are grouped together. Each flag belongs to one project.

**FeatureFlag**: A named switch representing whether a particular feature in a project is enabled or disabled. It has one owner responsible for its maintenance.
_Avoid_: Feature as the entity name, because a feature and the flag controlling it are different concepts.

**User**: A person using the flag management panel. They may own flags or act as an administrator.
_Avoid_: Confusing panel users with people receiving a feature in an external application.

**Owner**: The user responsible for maintaining a particular flag. Ownership applies to the flag rather than the whole project.

**Administrator**: A user overseeing projects and flags belonging to all owners.

**FlagPurpose**: A classification of why a flag is used. `RELEASE` means introducing a new feature, and `OPERATIONAL` means controlling an existing feature's operation.

**Key**: A readable technical name for a flag, such as `new-checkout`. It is unique within a project.

**Review date**: An optional date for checking whether a flag is still needed. Reaching this date does not change the flag's state.
