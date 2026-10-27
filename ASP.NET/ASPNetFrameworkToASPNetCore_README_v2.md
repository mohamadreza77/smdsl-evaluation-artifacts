# ASP.NET Framework → ASP.NET Core SMDSL Evaluation Package

This package applies the frozen SMDSL comparative-evaluation protocol to the ASP.NET Framework → ASP.NET Core migration.

## Contents

- `ASPNetFrameworkToASPNetCore_EvaluationCase.model` — concrete SMDSL model conforming to the supplied SMDSL Ecore metamodel.
- `ASPNetFrameworkToASPNetCore_EvidenceRecord_v2.md` — human-readable case Evidence Record.
- `ASPNetFrameworkToASPNetCore_SourceRegister.csv` — Evidence Source Locations and corpus roles.
- `ASPNetFrameworkToASPNetCore_MKIRecord.csv` — 141 Migration Knowledge Items with evidence/model/evaluation coding.
- `ASPNetFrameworkToASPNetCore_MigrationConcernRecord.csv` — 12 Migration Concerns with SD/MR values.
- `ASPNetFrameworkToASPNetCore_BenchmarkQueryRecord.csv` — 8 frozen Core Benchmark Queries plus 7 ASP.NET-specific Extended Benchmark Queries.
- `ASPNetFrameworkToASPNetCore_ModelingDecisionRecord.csv` — 17 non-trivial modeling decisions.
- `ASPNetFrameworkToASPNetCore_ModelingActivityRecord.csv` — T1/T2 protocol estimates; T3 intentionally not estimated.
- `ASPNetFrameworkToASPNetCore_PractitionerSupplement.csv` — supplementary practitioner observations only.
- `ASPNetFrameworkToASPNetCore_ModelValidation_v2.txt` — structural/reference validation report.

## Reference-corpus policy

Official Microsoft migration documentation is authoritative. Official source/target framework and tooling documentation is used for corroboration. Practitioner material is supplementary and cannot override official migration semantics.

## Preliminary evaluation profile

- RA: 29 F / 112 P / 0 T / 0 U out of 141 MKIs.
- SE: 247 SE-2 / 145 SE-1 / 0 SE-0 out of 392 applicable facet occurrences.
- KC: 11/11 multi-source concerns have MR=1.
- Core AQ: 4 AQ-D / 4 AQ-P / 0 AQ-N.
- MO: 17 non-trivial Modeling Decisions; T3 not measured.

## Important interpretation rule

RA-P and SE-1 are intentional outcomes, not failures of extraction. They are used when SMDSL represents that a migration concept exists but important details remain in textual fields or when the metamodel lacks a first-class structure for the complete semantics (for example alternative-strategy choice, dependency ordering, or migration phase).
