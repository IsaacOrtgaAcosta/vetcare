# VetCare — Architecture and repository audit

## Snapshot and method

2026-12-16; local `feat/pet-query-api` at `c271baece211669d09ea6958a0f91ab7261b2d23`. All twelve tracked files were read in full before documentation was written. Branches, recent local history, clean worktree, ignored-file inventory and relevant IDE configuration were inspected. No source, configuration or Git refs were changed in the original repository.

The original repository is `C:\Users\ortga\dev\vetcare`, outside this session's writable workspace. Documentation is delivered as a separate directory with repository-relative paths. Tests run in an isolated copy of the tracked files, with a copied dependency cache. These files are not yet installed or committed in the original repository.

## Complete tracked-file inventory

| File | Responsibility / findings |
| --- | --- |
| `.github/workflows/backend.yml` | PR/push checks for `main`, Ubuntu, Temurin 17, Maven `verify`, read-only contents permission, 10-minute timeout. |
| `.gitignore` | Excludes `.idea/`, `out/`, `*.iml`, `*.class`, `target/`. |
| `README.md` | Brief product description and Windows test/package instructions. No product specifications. |
| `backend/pom.xml` | Java 17 release, UTF-8, JUnit dependency, compiler and Surefire plugins. Plain JAR packaging. |
| `backend/.mvn/wrapper/maven-wrapper.properties` | Wrapper 3.3.4, only-script distribution, Maven 3.10.2 from Maven Central. No distribution checksum configured. |
| `backend/mvnw` | Standard Unix wrapper bootstrap, including optional checksum support. Tracked mode 100644; CI invokes through `bash`. |
| `backend/mvnw.cmd` | Standard Windows wrapper bootstrap. |
| `backend/src/main/java/io/github/isaacortgaacosta/vetcare/Main.java` | Hardcoded two-pet console demo; catches `IllegalArgumentException`. |
| `backend/src/main/java/io/github/isaacortgaacosta/vetcare/Pet.java` | Mutable object with validated constructor and three validated update methods. |
| `backend/src/main/java/io/github/isaacortgaacosta/vetcare/PetService.java` | Stateless in-memory list filter. Not a Spring service. |
| `backend/src/main/java/io/github/isaacortgaacosta/vetcare/VaccinationStatus.java` | Three enum values; no dates or derived calculation. |
| `backend/src/test/java/io/github/isaacortgaacosta/vetcare/PetTest.java` | Constructor/update validation and successful changes; parameterized cases. |

Ignored `.idea/`, `out/` and `backend/target/` exist locally. Relevant IDE files select Temurin 17 and import `backend/pom.xml`; `modules.xml` also references `backend/src/src.iml`, absent from the source inventory. This is local IDE residue, not an application architecture dependency. Generated classes and historical test reports are not source evidence for additional functionality. No other untracked application files were found. Private IDE workspace metadata was not exhaustively audited.

## Implemented structure

```mermaid
flowchart TD
  Main["Main: console demo"] --> Service["PetService: in-memory filter"]
  Main --> Pet["Pet: validated mutable state"]
  Service --> Pet
  Pet --> Status["VaccinationStatus enum"]
  Tests["PetTest: JUnit"] --> Pet
```

All application classes share `io.github.isaacortgaacosta.vetcare`. There is no dependency injection container, HTTP server, controller, transport DTO, repository, SQL connection, migration, authentication, authorization, file service, subscription integration, frontend or deployment definition.

`Pet` has no stable identifier, owner association, persistence annotation, version or equality override. Object identity is Java reference identity. `PetService` accepts caller-owned data and returns a new list of existing references. Filtering costs O(n) time and O(k) result space. The caller must enforce trusted input; there is no user boundary or tenant isolation. Mutable objects have no thread-safety guarantee.

## Dependencies and integrations

Versions below are copied from repository declarations, not recommendations for latest releases.

| Dependency/tool | Declared version | Scope |
| --- | --- | --- |
| Java | 17 (`maven.compiler.release`) | Build/runtime language baseline. |
| JUnit Jupiter | 5.11.4 | Test dependency; no runtime library declared. |
| Maven Compiler Plugin | 3.13.0 | Compile. |
| Maven Surefire Plugin | 3.5.2 | Unit-test discovery/execution. |
| Maven Wrapper | 3.3.4 | Bootstrap scripts. |
| Maven distribution | 3.10.2 | Build tool selected by wrapper. |
| `actions/checkout` | v7 | CI checkout. |
| `actions/setup-java` | v6 | CI JDK setup and Maven cache. |

Maven Central provides distribution/build artifacts. GitHub Actions provides CI. Java collections and numeric validation are JDK functionality. Transitive test/build artifacts are resolved by Maven; no lockfile or SBOM is committed. Versions were not independently checked for vulnerabilities or freshness during this source audit. No application-level external service is integrated.

## Verification

Observed environment: Temurin OpenJDK 17.0.20.1. Fresh verification in an isolated copy succeeded: Maven 3.10.2 `verify`, 30 tests, zero failures, zero errors and zero skipped; JAR packaging succeeded. The console demo was also executed and printed `No pets match the requested vaccination status`.

For isolation, verification used the already installed Maven distribution, offline mode, the copied `backend/pom.xml` and a copied local dependency repository. This exercised compilation, tests and packaging without writing to the original repository or downloading dependencies. Windows wrapper download/bootstrap, clean-machine dependency resolution and a new Linux CI execution were not independently exercised. Existing original Surefire reports also show 30 successful executions but predate this audit; the fresh run, not those historical reports, supports the current result.

From repository root, normal contributor commands are:

```powershell
cd backend
.\mvnw.cmd --batch-mode --no-transfer-progress verify
java -cp target/classes io.github.isaacortgaacosta.vetcare.Main
```

```bash
cd backend
bash ./mvnw --batch-mode --no-transfer-progress verify
java -cp target/classes io.github.isaacortgaacosta.vetcare.Main
```

`verify` compiles, tests and packages a normal JAR. There is no configured executable Main-Class manifest or Spring Boot repackaging; do not promise `java -jar` or a web URL. No root Maven aggregator exists.

The 30 test executions are 20 weight/name invalid-input cases, two valid weight/name changes, two null-status cases and six enum-based creation/update cases. There are no service, HTTP, persistence, permission or UI tests; no coverage percentage was measured.

## Findings and risk register

Priorities are audit recommendations, not business commitments. Current defects are distinguished from future release blockers.

| ID | Finding | Impact / classification | Recommended response |
| --- | --- | --- | --- |
| R01 | `PetService` dereferences null elements. | Current edge case; uncontrolled NPE for malformed caller input. | Decide null-element policy and test it before exposing a boundary. |
| R02 | Filter behavior has no tests. | Current verification debt; empty, order, duplicate, null and reference behavior unprotected. | Add focused service tests. |
| R03 | No identities, grants or authorization. | Future release blocker for shared or real user data; console demo is not an exposed service. | Design resource-level permission checks and denial tests before protected API use. |
| R04 | No persistence or stable IDs. | All demo state is lost on exit; cannot support product journeys. | Select SQL engine and introduce migrations with the first persisted vertical slice. |
| R05 | Names retain whitespace; weights have only mathematical constraints. | Product policy unresolved, not proven invalid behavior. | Ask before normalization, limits or species constraints. |
| R06 | Status is a mutable enum unrelated to vaccine dates. | Could diverge from future clinical records. | Resolve Q07 before deriving or scheduling vaccination status. |
| R07 | Result list shares mutable object references. | Caller updates affect input objects; later snapshot/concurrency expectations could fail. | Document current behavior; choose DTO/read model at API boundary. |
| R08 | Code exchange has no security contract. | Future unauthorized access risk if code alone becomes broad authority. | Define recipient binding, expiry, attempt limits, one-time consumption and grant scope. |
| R09 | PDFs have no storage or access design. | Future leakage, unsafe files and unbounded storage risks. | Private storage, access-controlled retrieval and explicit limits; choose scanning policy. |
| R10 | No authorship/history or conflict handling. | Confirmed MVP history requirements (E12-E14) are absent; shared clinic edits could lose changes. | Implement retained authorship/history; decide lifecycle (Q12) and consider optimistic locking. |
| R11 | Minimal README; branch name suggests an absent API. | Future agents may infer nonexistent endpoints/frameworks. | Use this evidence baseline; re-inspect source at each session. |
| R12 | Wrapper checksum absent; actions use version tags. | Build reproducibility/supply-chain hardening opportunity. | Consider distribution SHA-256 and reviewed immutable action pins; no versions changed here. |
| R13 | No production configuration, backups, observability or delivery pipeline. | Future operational blocker, not required for console demo. | Add when deployment and service targets are agreed. |
| R14 | Java exceptions have no HTTP mapping. | Future API could expose implementation messages or inconsistent statuses. | Agree transport error contract separately from domain validation. |

There is no evidence that microservices, event buses, caching, Kubernetes or a rewrite are currently necessary. The small shared package is proportionate to this stage; missing future layers should be added for actual features, not as empty architecture.

## Target direction and recommendations

PLANNED by owner: Spring Boot backend, SQL, React/TypeScript/Mantine web, React Native later. OPEN: framework versions, SQL vendor, ORM, API contract, authentication method, deployment and storage providers.

Owner clarification on 2026-12-16 establishes the collaborative MVP, clinic-level code grants/revocation, owner prohibition on changing veterinary records, amendment by any veterinarian of the responsible clinic, a separate owner-information section and retained authorship/change history for both sections (E10-E14). Owner diagnoses, notes, medication and scanned/device documents must remain usable without a subscribed treating veterinarian. These are planned rules; the audited code has no implementation of them.

RECOMMENDED authorization boundary: evaluate the authenticated individual, active clinic membership, active grant for the pet, record source and the action being requested. A clinic grant must not become a shared account; history needs the actual editor. Clinic revocation must apply across its members. The fact that a clinic can read a pet's history does not establish permission to rewrite records from another clinic (Q12). Owners cannot modify veterinary records through update, replacement or provenance changes; exact deletion/correction policy remains OPEN.

RECOMMENDED separation: keep veterinary-authored records distinguishable from owner submissions in storage, API responses and UI. A medical document submitted by an owner must retain owner-upload provenance even if it names an external veterinarian. Do not place the owner's contribution workflow behind a veterinary-subscription check. Select history/versioning and transaction mechanisms with the first persisted clinical slice; history is now a requirement, while its implementation remains a technical decision.

RECOMMENDED: evolve into one deployable modular backend with explicit boundaries for pets, clinical records, identities/access and documents as features require them. Keep validation independent of HTTP. Use controllers and transport DTOs at the boundary, application services for use cases, and repositories for persistence. Avoid automatically serializing a mutable persistence object as the public API.

RECOMMENDED: begin with one complete, tested pet query/persistence journey after its scope is agreed. A suggested list endpoint or package layout is not an existing contract. Keep API compatibility for the later mobile client in mind without building mobile now. Prefer request-time resource authorization and centralized grant checks; do not cache permission indefinitely after revocation.

See [DATABASE.md](DATABASE.md) for conceptual data options, [TASKS.md](TASKS.md) for proposed delivery slices and [DECISIONS.md](DECISIONS.md) for authority and open decisions.
