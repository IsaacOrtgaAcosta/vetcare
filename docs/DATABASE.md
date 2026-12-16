# VetCare — Data model

## Implemented persistence

NONE at audit commit `c271bae`. There is no database engine, schema, SQL script, ORM, migration, connection configuration or persistent repository. `Main` creates an `ArrayList`; `PetService` filters caller-provided objects. A pet disappears when process state is lost.

## Actual in-memory model

| Java field | Type | Existing constraint | Not implemented |
| --- | --- | --- | --- |
| `Pet.name` | `String` | Nonnull and `!isBlank()`; constructor and rename validate. | Normalization, length cap, uniqueness. |
| `Pet.weightKg` | `double` | Positive and finite; constructor and update validate. | Weight history, precision policy, clinical maximum. |
| `Pet.vaccinationStatus` | `VaccinationStatus` | Nonnull; three enum values. | Vaccine records, due dates, automatic status calculation. |

No field is an ID, foreign key or audit attribute. No ownership cardinality can be inferred from this object. Failed single-field updates preserve the prior field value. No atomic multi-field update, transaction or concurrent-write protection exists.

## Planned information

Owner intent requires pets, owners, veterinary access, vaccination/treatment information, analyses and other test results, allergies, chronic conditions, dates/periods and PDFs. A subscription condition for veterinarians is also part of the stated intent. These requirements do not establish table names, relationships, exact fields or retention policy.

Confirmed after the audit (E10-E14): access belongs to a clinic; veterinary records cannot be modified by owners but can be amended by any veterinarian of the responsible clinic. A separate owner section supports diagnoses, notes, medication and scanned/device-uploaded documents even without a subscribed treating vet. Both sources require authorship and change history. These are PLANNED requirements, not implemented tables.

## Recommended conceptual model — not a migration specification

SQL is the owner's chosen direction. Engine, identifiers, SQL types and ORM remain OPEN. The following candidate records expose design questions; agents must not generate a complete schema from this table without resolving the dependencies.

| Candidate concept | Purpose | Candidate information | Unresolved decision |
| --- | --- | --- | --- |
| Account | Authenticated actor. | Stable identifier and identity-provider mapping. | Authentication approach and account roles. |
| Pet | Stable pet record. | Identifier and current validated fields. | Extra attributes such as species/birth date are not yet requirements. |
| Ownership | Authority over a pet. | Account, pet, active authority. | Single owner FK versus relationship table; transfers and co-owners (Q04). |
| Clinic and membership | Clinic receives access; each veterinarian acts with an individual identity. | Clinic, account/member association and active membership. | Membership management, non-veterinary staff and joining/leaving policy (Q11). Exact SQL representation OPEN. |
| Access grant | Active clinic permission over a pet. | Pet, clinic recipient, grantor, grant/revocation timestamps, scope. | Permitted action details and expiry; entire-clinic recipient is confirmed (E11). |
| Verification challenge | Temporary grant confirmation flow. | Bound request, protected code representation, expiry, consumption and attempts. | Delivery and verification policy (Q05). Raw reusable codes are not recommended storage. |
| Veterinary record | Professional health information; owner edits forbidden. | Pet, originating clinic, individual author, record kind, relevant dates and agreed payload. | Table structure and date rules (Q07); cross-clinic edits/lifecycle (Q12). Any vet of the responsible clinic can amend. |
| Owner contribution | Separate important/additional information, including diagnosis, notes and medication. | Pet, owner submitter, contribution kind, dates and content. | Editable/deletable by whom and correction lifecycle (Q12); no veterinary subscription dependency. |
| Document metadata | Locate and control a PDF or other agreed scanned/device upload. | Pet, actual uploader, source section, storage key, type, size and timestamps. | Accepted formats, capture workflow, links, deletion and limits (Q09/Q12). A named external clinician is not the authenticated uploader. |
| Subscription entitlement | Veterinary eligibility. | Subscriber, entitlement state and effective period. | Subscriber type and expiry rules; payment provider not selected (Q08). |
| Change history | Required for veterinary records and owner contributions (E14). | Entity/source, original creator, individual actor for each revision, time and retained prior content. | Versioning structure, visibility, retention and corrections (Q06/Q12). History itself is no longer optional. |

Do not treat this list as approval for a role enum, generic JSON clinical payload, multi-level clinic hierarchy, paid tiers or a particular provider. Clinic-level grants themselves are confirmed. Do not add a single `owner_id` constraint until Q04 is resolved.

RECOMMENDED: represent provenance explicitly and immutably, bind author/editor identities to the authenticated actor, and authorize by record source plus clinic membership plus pet grant. Do not use the pet's current clinic as a substitute for the record's originating clinic. A shared table is possible if it enforces these boundaries; separate owner/veterinary tables are also possible. Neither physical layout is approved. Record source must not be changed by an owner to impersonate veterinary authorship.

## Recommended integrity and query strategy

- Use stable IDs and foreign keys once ownership and recipient scope are known. Choose ID type explicitly, rather than deriving IDs from a pet's name.
- Preserve existing validation at the domain boundary. Add compatible database constraints after choosing SQL types; a positive-value check alone does not establish portable NaN/infinity behavior.
- If enum values are stored as text, define legal values and a migration policy. Avoid persisting ordinal positions.
- Choose numeric precision for weight deliberately. Do not silently migrate from Java `double` to decimal or invent rounding rules.
- Model active/revoked access explicitly. Index actual access checks, normally by pet and recipient; select exact indexes after defining queries and measuring plans.
- Consider optimistic locking for concurrent permitted edits, including different veterinarians in the same clinic, and atomic grant/code consumption. No locking strategy is implemented or approved; retaining history is required.
- Prefer private file/object storage with SQL metadata for PDFs, subject to hosting constraints. Object storage provider and SQL BLOB alternative remain undecided.
- Avoid public document URLs and real personal data in fixtures. Logs and audit details should not expose verification codes or unnecessary health documents.

## Migration and operational acceptance proposals

RECOMMENDED: choose a migration tool with the first schema, record migrations in Git, and test against the selected SQL engine. No Flyway/Liquibase decision exists today. A developer should be able to create an empty database from versioned migrations, start the application and persist/retrieve a test pet across a restart. Ownership checks must be verified before an external user can query it.

Before a pilot, agree backup recovery objectives, exercise restore, define exports and deletion/retention semantics, and cover revocation for both metadata and file retrieval. No numerical recovery or retention target has been set. Deleting a grant must not implicitly delete a pet's clinical history without an approved policy.

Related decisions: E10-E14 and [PRD remaining questions](PRD.md#open-decisions); task proposals D02-D08 in [TASKS.md](TASKS.md).
