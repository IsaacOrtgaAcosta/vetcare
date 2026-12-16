# VetCare — Instructions for coding agents

## Purpose and authority

VetCare is intended to centralize pet health records for owners and explicitly authorized veterinary professionals. Read the actual source before making changes. Documentation is a baseline, not a substitute for inspection.

At documentation baseline `c271baece211669d09ea6958a0f91ab7261b2d23`, the project is a small Java 17 console/domain application, not a Spring Boot API. `feat/pet-query-api` initially pointed at the same commit as local `main`. Recheck branches and state; do not assume those facts remain current.

Distinguish IMPLEMENTED, PARTIAL, PLANNED, RECOMMENDED and OPEN using [docs/PRD.md](docs/PRD.md). Never turn a recommendation into a business decision. Current user instructions take precedence over this project guidance; preserve explicit constraints and local work.

## Session startup

1. Read this file, [docs/DECISIONS.md](docs/DECISIONS.md), [docs/TASKS.md](docs/TASKS.md) and the documents relevant to the task.
2. Inspect `git status --short --branch`, current HEAD, diff and applicable nested instructions. Preserve unrelated changes; never reset them to obtain a clean tree.
3. Inspect the relevant implementation and tests. Confirm frameworks, paths and commands actually exist before using them.
4. Identify the authorized outcome, acceptance criteria, blockers and realistic effort. Ask only for policies needed for that outcome; continue independent work while awaiting answers.
5. In a documentation-only or analysis phase, do not edit source, dependencies, workflows or database schema.

## Product direction and unknowns

Owner direction: Java/Spring Boot backend, SQL database, React + TypeScript + Mantine web; React Native later. These are directions, not proof of installed dependencies.

Owner intent includes vaccinations, treatments, analyses/test results, allergies, chronic conditions, PDFs and owner-controlled access through a code for subscribed veterinarians. Appointments, chat, prescriptions, inventory, automated reminders and AI clinical functions are not established requirements.

Confirmed owner decisions E10-E14 (2026-12-16): the MVP includes owners and veterinarians with code access and revocation; the recipient is the entire clinic. Owners must never modify veterinary records. Any veterinarian in the responsible authorized clinic may amend them, preserving the identity of each editor. Owners have a separate section for important/additional information, diagnoses, notes, medication and scanned/device-uploaded documents, including without a subscribed treating veterinarian. Preserve authorship and change history for both sources. These are requirements, not recommendations, and none is implemented at the audit baseline.

Do not re-ask the resolved owner-only-versus-collaborative, individual-versus-clinic or exclusive-author-edit questions. Before affected implementation, refine the release checklist, co-owner authority, code lifecycle, clinic membership/staff lifecycle, subscription entitlements, upload limits/formats, clinical date rules and record correction/deletion policy. Cross-clinic amendment rights and edits to owner contributions remain OPEN. Use Q/T identifiers in DECISIONS. Do not guess security-sensitive or clinical policy or select commercial tiers/providers as if approved.

## Working with the owner

The owner is learning Java/Spring Boot through real feature delivery. Explain architecture and tradeoffs clearly. For learning assistance, help the owner reason and use small relevant examples; do not provide full feature solutions by default. When explicitly asked to implement, implement within that authorization. Propose complete end-to-end outcomes with realistic estimates; avoid disconnected exercises and needless rewrites.

Keep code, identifiers and code examples in English. Use established project naming and preserve behavior unless changing it is part of the accepted task. Best practices should be proportional to this small project.

The owner requests a checkpoint halfway through the agreed MVP, followed by Codex setup guidance before using it for the remaining implementation. Do not claim that threshold based on file count or this documentation session. Core collaborative MVP scope is confirmed; detailed release criteria and effort still need refinement. An explicit task such as this documentation audit is independent authorization for that task.

## Current layout and verification

```text
backend/pom.xml
backend/src/main/java/io/github/isaacortgaacosta/vetcare/
backend/src/test/java/io/github/isaacortgaacosta/vetcare/
.github/workflows/backend.yml
docs/
```

From `backend/`, use `.\mvnw.cmd --batch-mode --no-transfer-progress verify` on Windows or `bash ./mvnw --batch-mode --no-transfer-progress verify` on Unix. JDK 17 is the declared baseline. Run the console demo using `java -cp target/classes io.github.isaacortgaacosta.vetcare.Main`. There is no configured `java -jar` launcher or web server at baseline.

The existing suite covers `Pet` with 30 executions, not `PetService`, HTTP, persistence or permissions. Report exactly what was run and where. A local green build does not prove a remote CI run. If tools/network prevent verification, state that explicitly rather than claiming success.

## Implementation guardrails

- Retain name nonblank, finite positive weight and nonnull vaccination status unless an authorized change revises them. Do not silently trim names or add clinical limits.
- `PetService` currently returns a new list of shared mutable pet references; null elements throw NPE. Decide/test intended semantics before changing this contract.
- Keep domain validation distinct from transport errors and persistence constraints as those layers are added.
- Do not add empty frameworks, speculative abstractions or distributed infrastructure. Recommended architecture is a proportionate modular backend; it is not an accepted migration mandate.
- Before real user data is exposed, implement resource-level authorization and test cross-user access and revocation, including document retrieval.
- Enforce clinic membership and active pet grants while retaining individual actor identities. Deny owner changes to veterinary records server-side. Preserve record source, authorship and revision history; do not turn an owner-uploaded external report into a vet-authored record. The owner section must work without a veterinary subscription. Do not infer cross-clinic write authority from shared read access.
- Never commit secrets, verification codes, real health documents or local generated/IDE outputs. Use synthetic fixtures.
- Run checks relevant to changed behavior; add meaningful tests for business rules, API contracts, permissions and persistence when those features exist.
- Do not change framework/dependency versions incidentally. Verify compatibility and current primary documentation when selecting them.
- Do not commit, push, publish or change external systems beyond the user's authorization.

## Documentation maintenance and handoff

Before completing any feature:

- Review and update all affected Markdown files.
- Keep documentation consistent with the implementation.
- Never invent or silently change business requirements.
- Clearly distinguish implemented, planned, recommended
  and unresolved functionality.
- Update feature and task statuses when applicable.
- Record approved architectural and business decisions
  in DECISIONS.md, preserving decision history.
- Keep proposed schemas, endpoints and UI flows explicitly
  marked as proposals until approved.
- Report the outcome, files changed, checks performed,
  documentation updates and remaining blockers.
- Do not commit or push without user authorization.