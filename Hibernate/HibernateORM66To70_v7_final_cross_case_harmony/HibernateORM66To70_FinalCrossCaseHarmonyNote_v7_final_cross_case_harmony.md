# Hibernate ORM 6.6.x → 7.0.x — Post-Freeze Cross-Case Re-Adjudication

**Revision:** `v7_final_cross_case_harmony`  
**Scope:** targeted Step-2 correction after the six-case harmony audit.  
**Principle:** same evaluation criterion across cases does not require identical coding outcomes; each proposed change was checked against the evaluation protocol, the concrete model, and the registered ESL evidence.

## Accepted changes

1. `HIB-MKI-006`: `EFFECT:2 -> EFFECT:1`; `RA-F -> RA-P`.
   - Structure captures the SchemaManager contract relationship.
   - The bytecode incompatibility risk remains in `SemanticEffect.rationale`.

2. `HIB-MKI-007`: `EFFECT:2 -> EFFECT:1`; `RA-F -> RA-P`.
   - Structure captures `int -> Integer`.
   - The auto-unboxing `NullPointerException` risk remains textual.

3. `HIB-MKI-048`: `EFFECT:2 -> EFFECT:1`; `RA-F -> RA-P`.
   - Structure captures a broad JDBC-exception interpretation/hierarchy change.
   - The specific `LockAcquisitionException extends PessimisticLockException` consequence remains textual.

4. `HIB-MKI-139`: `EFFECT:2 -> EFFECT:1`; `RA-F -> RA-P`.
   - A dedicated workflow Step captures the testing action.
   - The SemanticEffect only types `VALIDATION_REQUIRED`; the specific validation scope is textual.

5. `HIB-MKI-142`: add `CLEANUP` with `CLEANUP:0`; `RA-P` unchanged.
   - The practitioner source explicitly calls four settings temporary emergency brakes and says to plan to remove them after migration.
   - `cleanupRequired` exists only on `Bridge` in the frozen metamodel.
   - These settings are correctly `Preservation`s, not Bridges, so forcing a Bridge would distort the migration semantics.

## Rejected / retained

- `HIB-MKI-141`: **retain `EFFECT:2` and `RA-F`**.
  - The validated end state is explicitly represented by the target Feature `Validated Hibernate ORM 7.0 project`.
  - A dedicated final Strategy Step states that the application must compile, start, and pass the migration test suite.
  - No indispensable residual effect meaning is left only in generic prose.

- `HIB-MKI-026`: **no change**.
  - Its approximation target remains `TGT:1` because the target is a family of intent-dependent mechanisms whose exact choice is textual.

## Resulting profile

- RA: **70 F / 65 P / 0 T / 0 U**
- SE: **357 SE-2 / 69 SE-1 / 4 SE-0** across **430** facet occurrences
- SE-0: `COND=2`, `PRE=1`, `CLEANUP=1`
- CBQ-01: unchanged (**8 items**, QSB **11**)
- Core/Extended AQ and QSB: unchanged
- KC: unchanged
- Model inventory: unchanged
- MD count: unchanged (**39**)

## Artifact-change boundary

Changed:
- MKI Record
- Modeling Decision Record (append-only clarification to `HIB-MD-031`)
- Evidence Record
- Validation record

Copied unchanged under the new revision name:
- Source Register
- Migration Concern Record
- Benchmark Query Record
- Concrete SMDSL model

No source corpus expansion, MKI addition/removal, concern change, query-answer change, or model restructuring was performed.


## Final cross-case harmony verification

The final six-case verification found one remaining Hibernate protocol-format inconsistency: CBQ-03 through CBQ-08 were paraphrased instead of using the frozen Core Benchmark Query catalogue verbatim.

Accepted correction:
- CBQ-03 through CBQ-08 QueryText restored exactly to the frozen catalogue.
- RASs, AQ classes, QSBs, contributing ESLs, rationales, RA/SE, KC, MJ/MDD, and the concrete model are unchanged.

This is a protocol wording repair only; it does not alter the substantive Hibernate evaluation.

## Final CBQ-03 correction

The final verifier correctly identified that restoring the full frozen CBQ-03 wording exposes one evidence-derived scoped prerequisite that v6 omitted:

- `HIB-MKI-123`: Sybase ASE XML support must be enabled before using the new XML array mapping.
- Added source: `HIB-ESL-051`.
- CBQ-03 RAS becomes `HIB-MKI-001;HIB-MKI-002;HIB-MKI-123`.
- CBQ-03 QSB changes `5 → 6`.
- Core QSB becomes `11, 34, 6, 0, 6, 15, 54, 9`; median remains `10`.
- AQ remains `AQ-P`.
- No model, MKI, RA/SE, KC, concern, or Modeling Decision change is made.

This supersedes the v6 note that no answer-set/QSB recomputation was required.
