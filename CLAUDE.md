# VetCare — Claude Code entry point

Read and follow [AGENTS.md](AGENTS.md) as the shared project guidance. It contains the owner collaboration model, source-inspection workflow, implementation guardrails and verification commands. Do not maintain a divergent copy of those policies here.

Then read:

| Document | Purpose |
| --- | --- |
| [docs/PRD.md](docs/PRD.md) | Product intent, implementation states, existing rules, acceptance criteria and open questions. |
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | Audited repository inventory, actual dependencies, limitations and risks. |
| [docs/DATABASE.md](docs/DATABASE.md) | Actual in-memory model and explicitly proposed persistence design. |
| [docs/DESIGN-SYSTEM.md](docs/DESIGN-SYSTEM.md) | Absent UI baseline and planned web direction. |
| [docs/TASKS.md](docs/TASKS.md) | Completed foundation and recommended, unstarted feature slices. |
| [docs/ROADMAP.md](docs/ROADMAP.md) | Proposed sequencing, release gates and learning/Codex checkpoint. |
| [docs/DECISIONS.md](docs/DECISIONS.md) | Observed choices, owner directions, recommendations and unresolved policies. |

Baseline: commit `c271baece211669d09ea6958a0f91ab7261b2d23`, audited 2026-12-16. Actual code is Java 17 with Maven/JUnit and a console demo. Spring Boot, SQL, React/TypeScript/Mantine and React Native are planned, not installed. No HTTP endpoints, users, grants, subscriptions or PDF service exist at baseline.

Owner clarification E10-E14, 2026-12-16: collaborative MVP; clinic-level code access/revocation; owners never modify veterinary records; any veterinarian in the responsible clinic may amend, recording each editor. Separate owner section accepts diagnoses, notes, medication and scanned/device documents even without a subscribed treating vet. Preserve authorship and change history for both sources. Treat these as confirmed planned requirements. Do not reopen resolved questions or infer cross-clinic write rights. See the shared instructions and remaining Q11/Q12 policy details.

At each session, recheck repository state and relevant source. Do not infer API implementation from the branch name `feat/pet-query-api`. Do not implement OPEN policies from a suggested table. Documentation-only authorization does not permit source changes. Keep code in English and support the owner's learning through complete, realistic feature outcomes; respect explicit implementation requests when given.
