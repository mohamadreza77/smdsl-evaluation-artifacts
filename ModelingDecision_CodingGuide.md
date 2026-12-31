# Modeling Decision coding audit — researcher-reviewed adaptation

**Researcher addendum and provenance note**

This document is a researcher-reviewed adaptation of Claude's original coding audit report, `MD_coding_audit_report.md`, which is retained separately and unchanged as the audit of record. The original audit findings and recommendations are reproduced below, with substantive researcher amendments explicitly labelled. The amendments clarify the researcher's role in finalizing the classifications and qualify the interpretation of O4. They represent the researcher's judgement, not statements independently verified by the auditor. No numerical results or classification corrections have been changed. The coding-guide refinements below are audit recommendations, not evidence that an additional coding round was conducted.

---

**Inputs**
- `ModelingDecisionThemes_with_origins.csv` (180 rows).
- Claude’s blind codes for the 36-decision sample, recorded in the project as `claude/MD_BlindSample36_Claude_coding.csv` before the full table was revealed.

**Status of this audit (original auditor disclosure).** This is an LLM-versus-LLM consistency check. It is not independent human inter-rater validation. The disclosures in the blind-sample note still apply:
- I had prior exposure to the records.
- Report 12 had already shown me one theme label (ANDX-MD-005 = G).
- I was familiar with Report 12's list of SMDSL limitations.
- I am probably the same model family as the original coder.

## 1. Integrity

- **Decision fields:** the 180 DecisionIDs and the six decision fields (MKI_IDs, Question, Alternatives, ChosenRepresentation, Rationale, Evidence) match the frozen ModelingDecisionRecord CSVs exactly, with 0 mismatches.
- **Theme counts:** these reproduce Report 12 Analysis A exactly (54 / 47 / 24 / 15 / 14 / 13 / 13), as does the case × theme table.
- **Original origin counts:**

  | O1 | O2 | O3 | O4 | O5 |
  |---|---|---|---|---|
  | 36 | 27 | 85 | 25 | 7 |

## 2. Blind-sample agreement (n = 36)

| | Agreement | Cohen's κ | Bootstrap 95% CI |
|---|---|---|---|
| Theme | 32/36 (88.9%) | 0.86 | 0.72–0.97 |
| Origin (5 codes) | 27/36 (75.0%) | 0.64 | 0.41–0.83 |
| Origin with O1 and O3 merged | 33/36 (91.7%) | 0.81 | — |
| O4 or O5 vs rest | 35/36 (97.2%) | 0.84 | — |
| O4 vs rest | 34/36 (94.4%) | 0.64 | — |

With only 36 decisions, the confidence intervals are wide. The low prevalence of O4 makes κ for O4 alone unstable.

### Theme disagreements

| Decision | Blind | Table | Assessment |
|---|---|---|---|
| ASP-MD-008 | R | N | Table is better: the question is about a relationship between migration paths. |
| ASP-MD-017 | R | N | Table is better: the question is about a relationship between migration paths. |
| ANG-MD-017 | R | C | Table is defensible: the rationale is about not inferring cleanup. |
| ANG-MD-026 | E | W | Recommend E: the issue is source/application scope, not ordering. Consistent with ANDX-MD-024 and JAK-MD-018. |

### Origin disagreements

| Decision | Blind | Table | Assessment |
|---|---|---|---|
| ASP-MD-008 | O3 | O1 | O1/O3 boundary |
| ASP-MD-017 | O3 | O1 | O1/O3 boundary |
| HIB-MD-005 | O1 | O3 | O1/O3 boundary |
| JAK-MD-011 | O1 | O3 | O1/O3 boundary |
| VUE-MD-002 | O1 | O3 | O1/O3 boundary |
| VUE-MD-006 | O3 | O1 | Table corrected to O3 (theme G; the decision is about granularity) |
| ANG-MD-017 | O3 | O2 | Table is defensible |
| ANDX-MD-014 | O1 | O4 | Table is defensible; O5 (O1+O4) is also defensible |
| HIB-MD-021 | O4 | O5 | Table corrected to O4 (consistency; see §3) |

Six of the nine origin disagreements are O1↔O3 swaps, in both directions. The O1/O3 boundary is the main source of unreliability. The table does not apply it consistently either. For example:
- Explicitly documented absence of an equivalent is coded O3 in HIB-MD-005, ASP-MD-010, HIB-MD-027, JAK-MD-007 and ANG-MD-031.
- Comparable explicit cases are coded O1 in VUE-MD-011, ANG-MD-006, ANG-MD-021, HIB-MD-004 and HIB-MD-037.
- ANG-MD-021 and ANG-MD-031 cover the same filter/orderBy no-direct items but carry different origins.

## 3. Full-table audit

### Substantive coding errors corrected (8)

**Origin: alternatives whose choice relation stays textual**
- HIB-MD-006, HIB-MD-008, HIB-MD-021: O5 → O4.
- The same pattern is coded O4 in ASP-MD-001, ASP-MD-012, JAK-MD-019 and HIB-MD-039.
- HIB-MD-008 and HIB-MD-039 share an identical encoding (several target Features in one Transformation, with the choice only in relation text) but received different codes.
- Under the guide's decision rule, a first-class alternative-set construct would remove the issue. The existence of the alternatives is the subject matter, not a competing trigger.
- HIB-MD-020 stays O5: the semantics-based preference and the Preservation make the domain component material in its own right.

**Origin: other corrections**
- **VUE-MD-006: O1 → O3.** This is the only G/O1 row in the table. Splitting explicitly distinguished forms is a granularity choice under the guide's O3 definition.
- **JAK-MD-008: O1 → O5 (O1+O4).** This is an implicit limitation: the vendor-continuation status is kept only as text. JAK-MD-021 itself records that SMDSL has no support-status vocabulary, including for vendor extensions.
- **ASP-MD-005: O3 → O5 (O3+O4).** The record states an artificial source-side placement made "to avoid a target→target Transformation". SMDSL has no intermediate phase, which is the same limitation as in ANDX-MD-028 and HIB-MD-033.

**Theme**
- **ANG-MD-026: W → E**, as explained in §2.
- **ANDX-MD-001: R → C.** The guide lists support lifecycle under C, and ANG-MD-035 is coded C.

### Reasonable judgement differences (flagged, not changed)
- **ANDX-MD-014:** O4, O5 or O1 are all defensible.
- **HIB-MD-028:** O2 would be defensible; diagnostics are an evidential matter.
- **HIB-MD-012:** O3, with O4 arguable by analogy with HIB-MD-039.
- **ANG-MD-009:** the DOM-ownership limitation is not grounded in the record.
- **ASP-MD-012 (O4) vs ASP-MD-017 (O1):** the structure is the same; the difference rests on how the question is framed.
- **O1/O3 boundary cases (15 rows):** these are marked in the CSV.

### Systematic observations

**1. O4 is anchored to the pre-existing limitation tags.**
- 24 of the 25 original O4 codes carry an `IllustrativeDesignLimitation` tag, and 24 of the 25 tags became O4. The exceptions are HIB-MD-033, which is O4 without a tag, and HIB-MD-031, which is tagged but coded O5.
- The guide says a tag is not sufficient by itself, but in practice the tags almost determine O4.
- O4 therefore mostly reflects whether the researcher wrote the limitation into the record. Implicit limitations, such as those in ASP-MD-005 and JAK-MD-008, are undercounted.
- **Consequence (researcher amendment):** implicit language limitations may remain underidentified. The O4 count is the observed classification frequency, not an established lower bound.

**2. O5 drifted by case.**
- Six of the seven original O5 codes were in Hibernate, using a "D+L" label for patterns that are coded O4 in ASP.NET and Jakarta.
- After correction, O5 = 6: ASP 1, Java 2, Hibernate 3.

**3. Mandatory-AutomationDegree decisions are split across origins.**

| Decision | Origin | Why |
|---|---|---|
| VUE-MD-019 | O4 | — |
| ASP-MD-025 | O4 | The question is how to assign the mandatory value. |
| JAK-MD-028 | O5 | The question is evidence granularity, with the mandatory field also material. |
| HIB-MD-028 | O5 | The question is mainly whether diagnostics count as automation. |

The split is defensible on question framing, but it needs an explicit rule in the guide.

## 4. Audited distributions

### Themes
- All seven themes now occur in all six cases: E gains Angular, and W in Angular falls to 2.

| Theme | Vue | ASP | Java | Angular | Android | Hibernate | Total |
|---|---|---|---|---|---|---|---|
| R | 5 | 10 | 3 | 17 | 7 | 11 | 53 (29.4%) |
| N | 11 | 10 | 3 | 6 | 3 | 14 | 47 (26.1%) |
| C | 1 | 3 | 8 | 5 | 4 | 4 | 25 (13.9%) |
| A | 2 | 2 | 3 | 1 | 6 | 1 | 15 (8.3%) |
| E | 1 | 1 | 4 | 1 | 6 | 2 | 15 (8.3%) |
| G | 2 | 1 | 1 | 1 | 4 | 4 | 13 (7.2%) |
| W | 1 | 1 | 2 | 2 | 3 | 3 | 12 (6.7%) |

### Origins

| Origin | Vue | ASP | Java | Angular | Android | Hibernate | Total |
|---|---|---|---|---|---|---|---|
| O1 | 9 | 7 | 4 | 7 | 1 | 6 | 34 (18.9%) |
| O2 | 2 | 3 | 6 | 5 | 8 | 3 | 27 (15.0%) |
| O3 | 9 | 11 | 7 | 16 | 21 | 21 | 85 (47.2%) |
| O4 | 3 | 6 | 5 | 5 | 3 | 6 | 28 (15.6%) |
| O5 | 0 | 1 | 2 | 0 | 0 | 3 | 6 (3.3%) |

- O1 + O3 = 119 (66.1%).
- O4 + O5 = 34 (18.9%).

### Theme × origin (audited)

| Theme | O1 | O2 | O3 | O4 | O5 |
|---|---|---|---|---|---|
| R | 6 | 0 | 44 | 2 | 1 |
| N | 24 | 2 | 13 | 7 | 1 |
| C | 4 | 4 | 7 | 8 | 2 |
| A | 0 | 1 | 7 | 5 | 2 |
| E | 0 | 15 | 0 | 0 | 0 |
| G | 0 | 0 | 13 | 0 | 0 |
| W | 0 | 5 | 1 | 6 | 0 |

## 5. Coding-guide refinements

**G1. Precedence rule for O1 vs O3.**
- Code **O3** when the source itself states the equivalence status, the alternative or the distinction, and the decision only selects the matching construct, granularity or placement.
- Code **O1** when the modeler had to determine an equivalence, approximation, scope or alternative relation that is not stated verbatim.
- Report O1+O3 combined ("non-defect semantic/encoding judgement") as the primary statistic. Give the O1/O3 split only with a reliability caveat.

**G2. Grounding for O4.**
- A limitation counts as grounded if either:
  - the record names it; or
  - the chosen representation exhibits a textual fallback, artificial placement or hosting, an evidence-poor mandatory value, or an omission, and that outcome can be traced to a specific metamodel element.
- Coders must assign origin without seeing the `IllustrativeDesignLimitation` tags.

**G3. Standard rules for recurring patterns.**

| Pattern | Code |
|---|---|
| Context-dependent alternatives whose choice or preference relation remains textual | O4 |
| …and a separate, material domain judgement (e.g., a semantics-based preference) | O5 |
| Alternatives fully discriminated by structural conditions | O1 or O3 under G1 |
| The question is how to assign a mandatory value without evidence | O4 |
| The question is what the evidence shows, with the mandatory field secondary | O2 (record O4 as a secondary component) |

**G4. Theme tie-breaks.**
- Support-lifecycle status → C.
- Source role or application scope → E, even when a Strategy is involved.
- Relation between alternative paths → N, unless the question concerns which construct role to use.

**G5. Secondary origin for every row.**
- Record a secondary origin for every row, not only for O5.
- Report a sensitivity range: O4 as primary origin vs O4 as any origin.

**G6. Reliability.**
- A second coder should be blind to the tags and to the first codes; ideally this is a human.
- Report κ for theme, for origin, and for O4-vs-rest, with confidence intervals.
- **Researcher amendment:** The researcher individually reviewed all 180 Modeling Decisions, revised the proposed classifications as necessary, and approved the final thematic and origin labels. Initial origin labels were proposed by an LLM, and Claude conducted the consistency audit. The final analytical judgements are the responsibility of the researcher.

## 6. Defensibility of Analysis A

**Defensible, with updates**
- **"Predominantly semantic":** R + N = 100/180 (55.6%; reported as 101). This describes the topic of decisions, not their origin: 57 of these 100 decisions are O3 encoding choices made with adequate constructs.
- **Recurrence across cases:** after the theme corrections, all seven themes occur in all six cases, up from six of seven.
- **"Judgement ≠ poor design":** supported. 66% of decisions are O1/O3 non-defect judgement and 15% are evidence-driven. Language limitation is the primary origin of 15.6% of decisions, or 18.9% including mixed.

**Interpretation of O4**
- O4 concentrates in N (alternative sets), C (scope, lifecycle, cleanup placement), A (tool identity, mandatory automation) and W (Strategy hosting, end-state, dependency). This matches Report 12's design implications.
- That match is partly circular: the tags that anchor O4 were written by the same researchers with the same limitation list in mind.

**Caveats to state in Report 12**
- **Researcher amendment:** Implicit language limitations may remain underidentified; the observed O4 frequency is not a proven lower bound.
- The O1/O3 split has low reliability (κ = 0.64 overall, with most disagreements O1↔O3).
- **Researcher amendment:** The initial origin labels were proposed by an LLM, and the consistency audit was conducted by an LLM. The researcher individually reviewed, refined as necessary, and approved the final classifications (see G6). No independent human inter-rater validation was conducted.
- Modeling Decisions were logged by a single researcher, so their completeness is bounded.
- The counts describe recorded decisions. They are not measures of effort or cost.
