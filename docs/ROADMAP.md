# VetCare — Proposed roadmap

This is a RECOMMENDED delivery sequence based on the `c271bae` audit and owner-confirmed decisions E10-E14. The MVP must include owners and veterinarians, clinic-level code grants/revocation, protected veterinary records, a separate owner-information section and authorship/change history. Detailed clinical scope, launch date, budget and milestone dates remain uncommitted. Phase effort cannot be obtained by summing old backlog estimates without refinement for clinic membership and history.

| Phase | Current state | Intended outcome | Exit gate | Backlog |
| --- | --- | --- | --- | --- |
| 0 — Domain foundation | IMPLEMENTED, limited | Java model, list filtering, test/build baseline. | Existing model tests pass; filtering gaps acknowledged. | I01–I05, D01 |
| 1 - Refinement and first API | PLANNED direction; sequence recommended | Refine the confirmed collaborative MVP and deliver a complete query journey through Spring Boot. | Recorded contract and release checklist; meaningful HTTP verification. | D02-D03 |
| 2 — Private persistent web journey | RECOMMENDED sequencing | Owner manages a persisted pet through the web app with resource isolation. | Restart-safe data, cross-user denial tests and usable main flow. | D04–D05 |
| 3 - Clinic collaboration and information sources | CONFIRMED MVP, unimplemented | Clinic access/revocation, protected veterinary records and separate owner diagnosis/note/medication contributions. | Owners cannot modify veterinary records; different clinic vets can amend with attributable history; owner section works without a subscribed treating vet. | D06-D07, D12 |
| 4 - Documents and entitlements | CONFIRMED documents; entitlement detail OPEN | Owner scanned/device uploads, private retrieval and agreed veterinary entitlement behavior. | Documents work without a subscribed treating vet; protected retrieval and clinic revocation verified. Billing scope remains Q08. | D08-D09 |
| 5 — Pilot readiness | RECOMMENDED gate | Deployable product with recovery and agreed release evidence. | D10 plus all accepted MVP criteria. | D10 |
| Later — Mobile | PLANNED later | React Native client on an established API. | Separate scope agreed after web feedback. | D11 |

Phases 3 and 4 may need to be interleaved: if subscription is required to grant access, entitlement behavior is a prerequisite for D06. PDF integration may be needed for the first agreed clinical journey. The table establishes outcomes, not permission to bypass dependencies.

## Confirmed MVP release boundary

The owner selected the collaborative MVP on 2026-12-16. Phases 1-2 may be development checkpoints, but a private-owner-only release does not meet the agreed MVP. Release must demonstrate a working clinic grant and revocation, individual veterinary editing identities, owner denial on veterinary records, separate owner contributions including documents without a subscribed treating vet, and preserved authorship/history for both sources. A mock code screen is insufficient. Detailed required fields, clinical types beyond the confirmed owner inputs and lifecycle policy still need refinement (Q01/Q07/Q12).

No appointments, chat, prescriptions, inventory, insurance, AI diagnosis, push reminders or payment tiers are implied by this roadmap. Add capabilities only when explicitly accepted. Vaccination periods are planned information; automated reminders are not an established requirement.

## Learning and Codex transition

Owner instruction: learn through complete workplace-style features, use English code, and discuss architecture as it becomes relevant. Explain decisions and ask the owner to reason about implementation when learning help is requested; avoid handing over complete feature solutions by default.

Owner instruction: announce the halfway point of the agreed MVP and explain Codex setup before using it for the remaining implementation. This session authorizes repository analysis/documentation; it does not establish that the halfway point has been reached or authorize implementing the rest. Core collaborative scope is now confirmed, but a credible percentage still needs a refined release checklist and estimates. Assess progress by completed, accepted end-to-end capabilities, with effort weighting if useful, rather than number of files or unit tests.

## Recommended review cadence

At completion of each slice, review its acceptance evidence and update TASKS, PRD status and DECISIONS. Revisit estimates when unknowns become decisions. Before starting a new slice, identify its product outcome, unresolved policies, realistic effort and verification gate. Dates should be set with actual availability; this document deliberately contains no invented calendar deadlines.
