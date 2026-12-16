# VetCare — Design system status and direction

## Implemented

No web/mobile frontend, components, CSS, theme tokens, design assets, screenshots, route definitions or frontend dependency manifest exists at `c271bae`. There is no established visual identity, production UI or accessibility conformance claim. Console strings in `Main` are demonstration output, not approved product copy.

## Planned by the owner

| Platform | Direction | Status |
| --- | --- | --- |
| Web | React + TypeScript + Mantine reusable components. | PLANNED; versions and build tool OPEN. |
| Mobile | React Native. | PLANNED for later; no implementation. |
| Code | English identifiers and code examples. | Owner instruction. |
| Product language/branding | No decision supplied. | OPEN Q10. Do not infer Spanish UI from the conversation language. |

Mantine is the selected web component direction. Reuse product semantics and design tokens where appropriate for mobile; do not assume Mantine web components can be used directly in React Native.

## Recommended foundation — not an approved visual specification

Start with Mantine defaults and a small shared theme rather than inventing a brand palette or building a second component library. Select primary color, typography, spacing, radii, density and breakpoints with the first screens. No hex colors, fonts, logo, dark mode requirement or device support matrix is currently approved.

| Area | Recommended contract | Acceptance proposal |
| --- | --- | --- |
| Forms | Visible labels, units and field-level errors tied to server validation. | Keyboard entry works; invalid inputs are identified in text; submitted values are preserved on recoverable errors. |
| Weight | Explicit kg unit; agreed locale formatting. | Client handles zero/invalid input and server rejects invalid values authoritatively. Precision policy remains OPEN. |
| Vaccination status | Stable mapping from API enum to translated labels. | Status is conveyed with text as well as color; UNKNOWN remains distinct from UP_TO_DATE. |
| Lists and detail | Reusable loading, empty, failed and populated states. | Empty results are distinguished from a failed request and permission denial. |
| Grant/revocation | Show the clinic as recipient and explain the scope. | Owner can identify and revoke the clinic grant. Individual vet identity remains visible on edits; membership details remain Q11. |
| Veterinary records | Read-only for owners; editing offered to permitted veterinarians of the responsible clinic. | Owner has no edit controls for these records; server also denies writes. Author and change history must be retained. History visibility details remain Q12. |
| Owner information | Separate section for important/additional information, diagnoses, notes, medication and scanned/device uploads. | Owner can contribute even when the treating vet has no subscription; content is distinguishable from veterinary-entered information. |
| History/provenance | Identify who submitted content and who made each permitted change. | Owner-uploaded external reports are attributed to the actual uploader; do not imply app verification or authorship by the external vet. Exact history UI/visibility remains Q12. |
| Documents | Clear upload progress, limits and failure feedback for accepted scanned/device files. | Invalid/oversized files produce actionable errors; retrieval follows resource permissions. Formats/capture workflow remain Q09. |
| Accessibility | Propose WCAG 2.2 AA as target, pending agreement. | Test keyboard navigation, focus, labels, contrast and status announcements; component defaults alone are insufficient evidence. |

## Candidate web flows

The confirmed MVP includes both owners and clinic veterinarians, grants/revocation and the separate owner-information section (E10-E14). RECOMMENDED screen structure: pet list/detail, distinguishable veterinary history and owner-information areas, document management, clinic access management and clinic-vet editing. The product sections and permission boundaries are confirmed; specific navigation routes, layouts and components are not implemented or finalized. Clinic membership administration depends on Q11.

The owner-information section must support a pet whose treating veterinarian does not use or subscribe to VetCare. Do not replace this workflow with an invitation/subscription prompt. Scanned documents can be supplied as files; camera capture, OCR and automatic diagnosis extraction have not been requested or approved.

Do not implement billing pages, appointment scheduling, prescription workflows, messaging or notifications merely because they are common in veterinary software. They are not established requirements here. Code delivery/verification is part of the intended access flow, but its channel and interface remain OPEN.

## First frontend slice acceptance proposal

After the backend contract and identity scope are agreed, one end-to-end pet list/detail slice should use TypeScript response types, Mantine components and all relevant request states. It should work at the agreed mobile/desktop widths and be keyboard usable. Add interaction tests for behavior with product impact, especially permissions and error handling; do not use snapshot counts as a usability guarantee.

Keep the design system updated as real components/tokens are adopted. Reference their actual file paths and versions then; this document must not be used to claim they exist now.
