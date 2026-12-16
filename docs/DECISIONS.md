# VetCare — Decision register

## Authority

Observed source choices describe the audited implementation. Owner instructions establish intended product direction. Audit recommendations remain proposals until accepted. An existing code behavior can be changed through an authorized feature; it must not be mistaken for an approved clinical policy.

When recording a new decision, include ID, date, status, question/context, explicit decision, decision maker/evidence, consequences and alternatives. Never promote OPEN or RECOMMENDED to accepted because a future agent repeats it.

## Established directions and observed choices

| ID | Status | Decision / evidence | Consequence |
| --- | --- | --- | --- |
| E01 | IMPLEMENTED | Java 17; `backend/pom.xml`, current source and CI. | Existing code/build must continue to compile for 17 unless an explicit change is authorized. |
| E02 | IMPLEMENTED | Maven wrapper, JUnit Jupiter and GitHub Actions; tracked build files. | Reuse existing verification workflow; no parallel build system needed. |
| E03 | IMPLEMENTED BEHAVIOR | Validated name, finite positive weight, nonnull vaccination enum; `Pet.java`. | Preserve or explicitly revise baseline AC01–AC05. No clinical date logic implied. |
| E04 | OWNER DIRECTION, NOT IMPLEMENTED | Spring Boot backend; React/TypeScript/Mantine web; SQL database. | Select concrete versions/providers when implementing; no existing framework setup to preserve. |
| E05 | OWNER DIRECTION, LATER | React Native mobile. | Keep future client integration possible; do not create mobile scaffolding now. |
| E06 | OWNER PRODUCT INTENT | Owner-maintained health records and PDFs; subscribed vet obtains access through owner code; owner revokes. | Implement explicit sharing authority; details remain OPEN. |
| E07 | OWNER WORKING AGREEMENT | English code, best practices, learn through complete realistic features and architectural discussion. | Agents guide learning; do not default to complete source solutions without request. |
| E08 | OWNER WORKING AGREEMENT | Announce halfway through MVP, then explain Codex setup before remaining implementation. | MVP boundary and progress criteria must be agreed before asserting halfway. Documentation audit is separately authorized. |
| E09 | CURRENT TASK CONSTRAINT | Documentation-only phase, deep repository review first. | No source, dependencies, workflow or schema changes in this phase. |
| E10 | OWNER CONFIRMED, PLANNED, 2026-12-16 | MVP includes owners and veterinarians with code-based access and owner revocation. | A private-owner-only release is insufficient for the MVP. Detailed clinical scope still needs refinement. |
| E11 | OWNER CONFIRMED, PLANNED, 2026-12-16 | Access is granted to the entire clinic. | Model clinic-level grants and individually identifiable actors; membership lifecycle remains OPEN. |
| E12 | OWNER CONFIRMED, PLANNED, 2026-12-16 | Owners never modify veterinary records. Any veterinarian of the responsible clinic can modify them, retaining who made each change. | Enforce in the backend; individual author is not the exclusive editor within that clinic. Cross-clinic writes remain Q12. |
| E13 | OWNER CONFIRMED, PLANNED, 2026-12-16 | Separate owner section supports important/additional information, diagnoses, scanned/device-uploaded documents, notes and medication, including without a subscribed treating vet. | Owner contribution workflow must not require a veterinary subscription; distinguish submission source from any professional named in an attachment. |
| E14 | OWNER CONFIRMED, PLANNED, 2026-12-16 | Preserve authorship and change history for both sources of information. | History is required, not optional. Storage/versioning, visibility and lifecycle policy still need refinement. |

## Recommendations awaiting acceptance

| ID | Proposal / reason | Consequences and alternatives |
| --- | --- | --- |
| P01 | One modular Spring Boot backend; size does not justify distributed services. | Simpler operations; revisit separation if concrete scaling/team needs arise. Microservices are an alternative, not a current need. |
| P02 | Transport DTOs and centralized resource authorization. | Clear API boundary and revocation checks; adds mapping effort. Exposing domain objects directly is simpler initially but couples clients to internals. |
| P03 | Versioned migrations and tests against the selected SQL engine. | Reproducible schema; engine/tool choice remains OPEN. In-memory-only tests do not establish production SQL behavior. |
| P04 | Private file storage plus SQL metadata. | Separates bytes from relational records; requires consistent lifecycle handling. SQL BLOB storage remains an option pending constraints. |
| P05 | Bound, expiring, single-use verification challenges with attempt controls. | Reduces access-code abuse; exact limits, identity and delivery flow require Q05. |
| P06 | Technical history representation and stale-write protection for shared updates. | Authorship/history are now required by E14; implementation strategy remains proposed. Retention and correction policy require Q06/Q12. |
| P07 | Small Mantine-based theme and accessible request states; propose WCAG 2.2 AA. | Avoids premature custom UI work; branding and accessibility target require Q10. |
| P08 | First close service-test gaps, then deliver agreed vertical slices. | Makes current semantics explicit without a broad rewrite. Scope still needs owner acceptance. |
| P09 | Build checksum/action revision hardening. | Improves integrity controls; exact hashes/revisions must be verified at implementation time. |

## Open decision register

The full questions and impacts are maintained in [PRD.md](PRD.md#open-decisions).

| ID | Status | Topic | Resolve before |
| --- | --- | --- | --- |
| Q01 | PARTLY RESOLVED | Collaborative MVP and owner section confirmed (E10/E13); detailed release checklist still OPEN. | Final milestone estimates and progress percentage. |
| Q02 | RESOLVED | Whole-clinic recipient (E11). | Implement clinic grants; membership details are Q11. |
| Q03 | RESOLVED | Owner prohibition, clinic-vet amendments, separate owner section and history (E12-E14). | Enforce confirmed rules; lifecycle/cross-clinic details are Q12. |
| Q04 | OPEN | Co-ownership and transfer authority. | Persistent ownership schema and sharing permissions. |
| Q05 | OPEN | Code delivery, identity binding, lifetime and attempts. | Verification implementation. |
| Q06 | OPEN | Operating scope, hosting, retention, export and recovery. | Real-data pilot and production operations. |
| Q07 | OPEN | Manual versus derived vaccination state and date rules. | Vaccine records and due-state logic. |
| Q08 | OPEN | Subscriber, entitlements, expiry and MVP billing scope. | Subscribed-vet access and commerce. |
| Q09 | OPEN | PDF limits, lifecycle, visibility and storage budget. | Upload/storage implementation. |
| Q10 | OPEN | Product language, branding, device/accessibility target. | Final web design acceptance. |
| Q11 | OPEN | Clinic membership management, non-veterinary staff, joining/leaving access. | Clinic membership and grant enforcement. |
| Q12 | OPEN | Cross-clinic amendments, owner-entry editing, history visibility, corrections/deletion and post-revocation behavior. | Affected record lifecycle behavior. |
| T01 | OPEN | Compatible Spring Boot version and whether Java 17 remains the target. | Adding Spring dependencies. |
| T02 | OPEN | SQL engine, identifier type, ORM/migration tool. | First persisted slice. |
| T03 | OPEN | API routes, payloads, errors, pagination and query defaults. | First HTTP slice. |
| T04 | OPEN | Authentication/session approach, providers and deployment. | Exposing protected resources. |

No payment vendor, email/SMS provider, database engine, cloud platform, auth token format or API endpoint has been selected. These are not omissions to fill with invented defaults in future documentation.

## Documentation audit record

2026-12-16, initial audit: all tracked source/configuration files reviewed at `c271baece211669d09ea6958a0f91ab7261b2d23`. Fresh isolated offline Maven 3.10.2 `verify` passed on Temurin 17.0.20.1: 30 tests, zero failures/errors/skips; JAR built and console demo ran successfully. No new remote CI execution or wrapper bootstrap was checked. Q01-Q03 were initially unanswered.

2026-12-16, owner clarification: E10-E14 accepted through the owner's explicit replies. The owner additionally confirmed that any veterinarian of the clinic can amend a veterinary record while retaining who made each change. All nine documents updated to remove the superseded MVP/recipient/editor uncertainty. Business requirements are confirmed; task sequencing, estimates and technical mechanisms remain proposals and this phase still authorizes documentation only.

Original repository remains unchanged; delivery is staged separately because session write permissions do not include the repository path. No commits, pushes, PRs or remote issue changes were made.
