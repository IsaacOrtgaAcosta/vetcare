# VetCare — Delivery backlog

## How to use this backlog

Snapshot: `c271bae`, 2026-12-16, with subsequent owner decisions E10-E14. DONE means present in the audited source, not a shipped product. D-series work is unstarted; its sequencing and technical breakdown are RECOMMENDED. The collaborative MVP, clinic recipient, protected veterinary records, owner section and authorship/history are confirmed requirements, not optional proposals. Source implementation still requires authorization beyond this documentation phase. Estimates are rough focused effort for an experienced developer, excluding learning, waiting and review; no deadline is committed. Re-estimate the affected slices for clinic membership, both information sources and history before starting them.

Current branch `feat/pet-query-api` has no API changes. Do not infer a committed task scope from its name. No source changes are authorized by this documentation phase.

## Completed foundation

| ID | Status | Result | Acceptance evidence |
| --- | --- | --- | --- |
| I01 | DONE | Java 17 Maven backend. | `pom.xml`, both wrapper scripts, README commands. |
| I02 | DONE | Validated mutable pet model. | `Pet.java`; baseline AC01–AC05 in PRD. |
| I03 | DONE, verification debt | Filter by vaccination status. | `PetService.java`; service tests absent. |
| I04 | DONE | Pet model tests. | 30 parameterized/unit executions in `PetTest`. |
| I05 | DONE | CI workflow for main PRs/pushes. | `.github/workflows/backend.yml`; remote current execution not rechecked. |

## Proposed next work

| ID | Priority / effort | Deliverable and dependencies | Acceptance / completion gate |
| --- | --- | --- | --- |
| D01 | Next; 0.5–1 day | Stabilize list filtering. Decide reject-versus-skip for null elements; document reference semantics. | Focused tests cover all statuses, empty/no-match, order, duplicates, null arguments and agreed null-element policy. Source inputs remain unchanged. `verify` passes. |
| D02 | Next decision; 0.5-1 day initially | Refine the confirmed collaborative MVP and next pet API journey. Finish the release checklist under Q01; decide identity/ownership scope before real data; choose compatible Spring Boot version. | Record E10-E14 as mandatory, contract/errors/persistence and explicit deferrals. Do not reopen owner-only versus collaborative release. |
| D03 | After D02; 2–4 days | Deliver the first pet query API slice with a deliberately selected data source. Resolve filter/order/pagination and error contract as needed. | Approved query returns expected pets; empty results and invalid filters behave as agreed; automated HTTP tests pass. If demo in-memory storage is used, label it and exclude real user data. No guessed endpoint paths are requirements. |
| D04 | Before a real pilot; 3–6 days | Persistent private pet journey. Resolve Q04/Q06, SQL engine, identity method and migrations. May need to be split during refinement. | Authorized owner creates/retrieves/updates a pet; restart preserves it; other users are denied; invalid data is rejected; migrations build a fresh database and integration tests use selected engine. |
| D05 | After contract and access model; 2–4 days | Web pet list/detail/edit slice using React/TypeScript/Mantine. | Agreed journey works against backend; loading/empty/error/success states, field errors and keyboard operation verified. No optimistic authorization in the client. |
| D06 | Mandatory MVP; initial 4-8 days, re-estimate membership | Clinic-level code grant and revocation. Resolve Q05/Q08/Q11; integrate authenticated individual clinic members. | Owner confirms named clinic; qualifying veterinarians access through their own accounts. Proposed expiry/replay/attempt controls pass; other clinics/pets denied. Revocation blocks every member under that grant, including document access. |
| D07 | Mandatory MVP; initial 2-5 days per type, re-estimate history | Veterinary record slice with author/history, backend through UI. Resolve Q07 and affected Q12 policy. | Owner writes denied at API and UI; two veterinarians in the responsible authorized clinic can amend under their own identities; original authorship and each prior version remain. Cross-clinic edits follow explicit policy. |
| D08 | Mandatory MVP; initial 3-5 days, re-estimate formats | Private scanned/device-document upload/retrieval through UI, including owner section. Resolve Q09 and affected Q12 policy. | Owner can attach approved files without a subscribed treating vet; actual uploader/source retained. Limits, protected retrieval, clinic revocation and agreed lifecycle tested. No unapproved OCR/camera feature assumed. |
| D09 | Conditional on Q08; estimate after policy | Subscription entitlement and any approved billing integration. | Activation, expiry, cancellation and repeated provider events follow agreed access rules; provider callbacks authenticated if a provider is used. No billing vendor selected. |
| D10 | Before external pilot; 2–5 days plus hosting setup | Deployment readiness, logs, recovery and journey verification. Resolve environment and service targets. | Reproducible deployment, secret/config separation, protected transport, restore exercise and critical owner/vet journey checks; agreed release gates satisfied. |
| D11 | Later, decision required | React Native mobile application. | Scope and effort estimated only after stable API, identity flow and pilot feedback. |
| D12 | Mandatory MVP; estimate after record/history refinement | Owner-information section, backend through UI: important/additional information, diagnosis, notes and medication. Integrate D08; refine editing/lifecycle under Q12. | With no subscribed treating vet, owner can add each agreed contribution type and attach a document; owner provenance is preserved and cannot be changed to veterinary provenance. History retained for any permitted amendment. Owner cannot modify veterinary records. |

Estimates do not imply that D04 is small enough for a single beginner session. Break work into reviewable units while preserving a complete functional outcome. Do not stop a feature at a scaffold without clearly identifying the unfinished acceptance criteria.

## Cross-cutting improvements

| ID | Recommendation | Acceptance proposal |
| --- | --- | --- |
| H01 | Build integrity: consider wrapper checksum and immutable action revisions (R12). | Verified artifact hash/revisions documented; Windows and Linux builds pass. Research exact values at implementation time. |
| H02 | Keep API and domain errors separate (R14). | HTTP tests exercise invalid input without leaking stack traces; domain rules remain covered. |
| H03 | Implement required authorship/history (E14); choose conflict handling with the first clinical slices (R10). | Every change has an identified actor and retained prior content; a stale update cannot silently overwrite a newer record under the agreed conflict policy. Test veterinary and owner-source boundaries. |
| H04 | Maintain documentation with each functional change. | Feature status, actual commands, schema/API changes and decision IDs updated with evidence. |

## Definition of done proposal

For each authorized slice: agreed acceptance criteria met, meaningful tests/checks pass, no unrelated source changes, no secrets or real owner data in Git, documentation reflects actual behavior, and remaining limitations are stated. Commit/push/PR actions follow the user's authorization; this audit creates none. A passing model test suite alone does not satisfy permission, persistence or clinical acceptance criteria.
