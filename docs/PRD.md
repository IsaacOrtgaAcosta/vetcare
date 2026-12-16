# VetCare — Product Requirements Document

## Evidence and status

Audit date: 2026-12-16. Repository: `IsaacOrtgaAcosta/vetcare`. Reviewed local branch: `feat/pet-query-api`, commit `c271baece211669d09ea6958a0f91ab7261b2d23`. The working tree was clean. Local `main` and the cached `origin/main` ref point to the same commit; remote freshness was not verified by fetching.

Status vocabulary used throughout this documentation:

| Label | Meaning |
| --- | --- |
| IMPLEMENTED | Present in the audited source; verification limits are stated separately. |
| PARTIAL | Some supporting behavior exists, but the stated product capability is incomplete. |
| PLANNED | Explicitly requested by the product owner, absent or incomplete in source. |
| RECOMMENDED | Proposed by this audit; not an approved business requirement or architecture decision. |
| OPEN | Requires a product or technical decision. Do not silently choose a policy. |

Source evidence is the twelve tracked files listed in [ARCHITECTURE.md](ARCHITECTURE.md). Product intent comes from the owner's instructions supplied with the documentation request. A branch name, historical conversation or suggested schema does not establish an implemented feature.

## Product intent

PLANNED: centralize each pet's health information so its owner and authorized veterinary professionals can consult and maintain it across consultations. Owners can upload PDF records and record dates, vaccination periods, tests and results. A subscribed veterinarian can obtain access using a verification code received by the owner and communicated to the veterinarian. Owners can revoke access, including when changing veterinarian.

The requested technology direction is React with TypeScript and Mantine for the web, Java with Spring Boot for the backend and a SQL database. React Native is a later mobile direction. Only Java and the Maven build are implemented today.

## Confirmed product decisions (2026-12-16)

PLANNED, explicitly confirmed by the owner after the code audit; none is implemented at the audited commit:

- The MVP includes both owners and veterinarians, with code-based access and owner revocation. A private-owner-only release does not satisfy this MVP.
- The access recipient is the entire clinic, not an individual veterinarian. Individual actors still need identifiable accounts so each change can be attributed.
- Owners must never modify veterinarian-entered records. Within the clinic responsible for a veterinary record, any veterinarian of that clinic may modify it, preserving the identity of each person making a change. Cross-clinic amendment rights are not established (Q12).
- Owners have a separate section for important and additional information. They can add diagnoses, scanned documents or files uploaded from a device, notes and medication, including when their treating veterinarian does not subscribe to the application. This workflow must not depend on a veterinary subscription.
- Preserve authorship and change history for both veterinary records and owner contributions. Uploading an external veterinarian's report does not make that veterinarian the authenticated author of the owner's upload.

### Confirmed permission boundaries

| Resource / action | Owner | Veterinarian in the responsible, authorized clinic |
| --- | --- | --- |
| Add information to the owner section | Allowed, including without a subscribed treating veterinarian. | Editing this section is not decided. |
| Modify a veterinary record | Denied, including through direct API requests. | Allowed to any veterinarian of that clinic; attribute each change individually. |
| Grant/revoke clinic access | Owner-controlled. Co-owner authority remains Q04. | Cannot bypass owner authorization. |
| Create veterinary records for an accessible pet | Owner uses the separate owner-information workflow. | Planned veterinary capability, subject to agreed subscription eligibility. |
| Amend records originating in another clinic | Owner remains denied. | Not decided; do not infer this from read access or another clinic grant (Q12). |

The representation of versions, exact history visibility, deletion/correction policy and edits to owner-authored information remain open. A code is a grant flow, not a shared clinic login.

## Actors and journeys

| Actor/journey | Status | Current limitation |
| --- | --- | --- |
| Owner records and updates a pet | PARTIAL | Java objects support three fields; no account, ownership, persistent record or UI. |
| Owner reviews health history | PLANNED | No clinical records or timeline. |
| Owner adds diagnoses, notes, medication and scanned/uploaded documents | PLANNED, MVP | Separate owner section; usable without a subscribed treating veterinarian. No implementation. |
| Veterinarian consults an unfamiliar pet's history | PLANNED | No identities, grants or query API. |
| Clinic obtains access through owner code | PLANNED, MVP | Whole-clinic recipient confirmed; delivery channel and code lifecycle OPEN. |
| Owner revokes clinic access | PLANNED, MVP | Whole-clinic grant revoked; technical mechanics and retained data policy OPEN. |
| Veterinarian subscribes | PLANNED | Subscription is an access condition in owner intent; pricing, billing and entitlement lifecycle OPEN. |

## Capability inventory

| ID | Capability | Status | Evidence / boundary |
| --- | --- | --- | --- |
| F01 | Construct a valid pet | IMPLEMENTED | `Pet` constructor, three mandatory values. |
| F02 | Rename, update weight and vaccination status | IMPLEMENTED | `Pet` methods validate before assignment. No persistence or authorization. |
| F03 | Filter a supplied list by vaccination status | IMPLEMENTED | `PetService.findByVaccinationStatus`; caller supplies all data. |
| F04 | Display a query result | PARTIAL | `Main` console demonstration only. |
| F05 | Accounts, owners, veterinarians and clinic membership | PLANNED | No implementation. Membership model OPEN. |
| F06 | Vaccinations, treatments, allergies and chronic conditions | PLANNED | A single vaccination enum does not implement these records. |
| F07 | Analyses, tests, dates, periods and results | PLANNED | No implementation; result structure OPEN. |
| F08 | PDF records and scanned/device-uploaded documents | PLANNED, MVP | No implementation; additional accepted formats and scan capture mechanism OPEN. |
| F09 | Clinic-level code-based access and owner revocation | PLANNED, MVP | No implementation. |
| F10 | Veterinary subscription | PLANNED | No implementation or payment integration. |
| F11 | Web application | PLANNED | No frontend manifest, screens or assets. |
| F12 | Mobile application | PLANNED, LATER | React Native direction only. |
| F13 | Separate owner-information section: diagnoses, notes, medication and documents | PLANNED, MVP | Must work without a subscribed veterinarian. No implementation. |
| F14 | Protected veterinary entries with clinic-veterinarian editing | PLANNED, MVP | Owners cannot modify; any vet in the responsible clinic may amend. No implementation. |
| F15 | Authorship and change history for both information sources | PLANNED, MVP | No implementation; retention and visibility details OPEN. |

No product feature is end-to-end usable by a real owner or veterinarian at this snapshot. Missing future capabilities are scope gaps, not automatically defects in the current small Java implementation.

## Existing business behavior and acceptance baseline

These are observed implementation rules, not newly approved clinical policies.

| ID | Rule / acceptance criterion | Verification |
| --- | --- | --- |
| AC01 | Construction rejects null, empty or Java-blank names with `IllegalArgumentException`. | `PetTest`, including space, tab and newline. |
| AC02 | Nonblank names are stored verbatim; no trimming, uniqueness or length limit exists. | Source inspection; boundary cases beyond existing tests unverified. |
| AC03 | Weight must be strictly positive and finite; zero, negatives, NaN and infinities are rejected. | `PetTest`. No species-specific upper bound. |
| AC04 | Vaccination status must be nonnull and one of `OVERDUE`, `UP_TO_DATE`, `UNKNOWN`. | Enum and `PetTest`. All transitions are allowed. |
| AC05 | A failed individual update preserves that field's prior value. | `PetTest`. No multi-field transaction exists. |
| AC06 | Filtering rejects a null list or null target status with `IllegalArgumentException`. | Source only; no service tests. |
| AC07 | Filtering returns matching references in input order; an empty input or no matches produces an empty list. | Source only. Duplicates retained; input not structurally modified. |
| AC08 | The result is a new mutable list sharing mutable `Pet` instances with the input. | Source only. No deep-copy or snapshot guarantee. |
| AC09 | A null list element causes `NullPointerException` when reached. | Observed gap, not an accepted input policy. |

`Main` creates Olivia (19.5 kg, OVERDUE) and Gilberto (7.0 kg, UNKNOWN), requests UP_TO_DATE and follows the empty-result message path. These are sample objects, not seeded users or production data.

## Proposed acceptance criteria for future capabilities

The confirmed rules above are requirements. Detailed acceptance criteria below translate those rules into proposed verification cases; technical controls and remaining policy choices still need refinement.

| Capability | Candidate acceptance criteria | Blocking decisions |
| --- | --- | --- |
| Persistent pet record | A permitted user can create, retrieve and update a pet; invalid values are rejected consistently; data survives restart; another user cannot access it without permission. | Q01, Q04, Q06 |
| Clinical history | Owner modification of veterinary records is denied by the backend; two different veterinarians in the responsible authorized clinic can amend a record under their own identities; owner and veterinary information remain distinguishable. | Q07, Q11, Q12 |
| Owner contributions | An owner can add a diagnosis, note, medication and scanned/device-uploaded document in the owner section even if the treating vet has no subscription. The submission is attributed to the owner. | Q09, Q12 |
| History | Creation records the actor and source; each permitted amendment retains prior content, actor identity and change time. Client-supplied authorship cannot impersonate another actor. Storage representation is a technical choice. | Q06, Q12 |
| Code-based grant | Owner confirmation grants access to the named clinic; qualifying clinic veterinarians use individual identities. Proposed controls: reject invalid, expired and reused challenges. | Q05, Q08, Q11 |
| Revocation | Owner revokes the clinic grant; subsequent protected requests by every member of that clinic, including document retrieval, are denied under that grant. Revocation must not erase recorded authorship/history. Already downloaded copies cannot be recalled. | Q05, Q11, Q12 |
| Documents | Owner can attach scanned/device files through the owner section without a subscribed treating vet; allowed files are retrievable only by permitted users; invalid/oversized files produce usable errors. | Q06, Q09, Q12 |
| Subscription | Access follows a documented entitlement policy through activation, expiry and cancellation. | Q08 |
| Web usability | Main journeys have accessible forms and explicit loading, empty, success and error states. | Q01, Q10 |

## Open decisions

| ID | Question | Why it matters |
| --- | --- | --- |
| Q01 | RESOLVED IN PART: MVP includes owners, veterinarians, code access/revocation and the separate owner section. What additional clinical record detail is mandatory for release? | Core collaboration scope confirmed; detailed release checklist remains to be refined. |
| Q02 | RESOLVED: grant recipient is the entire clinic. | Clinic-level authorization required; membership operations remain Q11. |
| Q03 | RESOLVED: owners never modify veterinary records; any veterinarian in the responsible clinic can amend; preserve authorship/history. Owners have a separate information section. | These are approved product rules. Remaining lifecycle questions are Q12. |
| Q04 | Can a pet have several owners? Who can transfer ownership, grant and revoke? | Determines ownership cardinality and authority. |
| Q05 | How does the owner receive a code; how is the requesting veterinarian identified; what are expiry, retry and revocation semantics? | Determines secure implementation and acceptance cases. |
| Q06 | Where will the product operate and be hosted? What retention, deletion, export and recovery expectations apply? | Needed before handling real owner information or selecting hosting. |
| Q07 | Is vaccination status manually maintained or derived from dated vaccine records? Which date rules apply? | Prevents incompatible clinical and scheduling assumptions. |
| Q08 | What does subscription cover, who subscribes, and what happens on expiry? Is billing part of MVP? | Subscription condition exists; commercial policy does not. |
| Q09 | PDF size/count limits, visibility, deletion and storage budget? | Bounds document handling. |
| Q10 | UI language, supported devices, branding and accessibility target? | Bounds frontend design. Code identifiers remain English. |
| Q11 | How are clinic memberships managed, and what access do non-veterinary staff or veterinarians joining/leaving a clinic receive? | Whole-clinic access must still authenticate individuals and enforce membership lifecycle. |
| Q12 | Can another clinic amend earlier veterinary records? Who may edit owner contributions, view history, correct/delete content or act after revocation? | Do not infer cross-clinic write authority or deletion rights; history preservation is already required. |

The owner answered Q01-Q03 on 2026-12-16 and confirmed that any veterinarian of the clinic may amend while preserving who made each change. These decisions supersede the initial unanswered draft. Do not re-ask the resolved parts; ask remaining questions when they block an authorized slice.

## Success and release scope

No launch date, user target, revenue target, availability target or clinical service guarantee has been approved. RECOMMENDED: measure successful completion of the agreed owner/veterinarian journey and permission failures before inventing growth targets. The roadmap is a proposed sequence, not a committed delivery schedule.
