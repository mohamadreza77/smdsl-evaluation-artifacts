# SMDSL Evaluation Artifacts

Research artifacts accompanying **“Modeling Software Platform Migration Knowledge: An Empirical and Analytical Evaluation of SMDSL”**, a manuscript prepared for *Software and Systems Modeling (SoSyM)*.

**SMDSL** is an EMF/Ecore-based domain-specific language for describing software platform migration knowledge: source and target capabilities, correspondences, applicability conditions, prerequisites, temporary compatibility mechanisms, preservation, semantic effects, and migration procedures. The evaluation studies the language's *representational and analytical capabilities*. It does **not** assess automated migration execution or developer productivity.

## Repository at a glance

- **Six documentation-grounded migration cases** evaluated against a fixed metamodel.
- **385 registered evidence source locations (ESLs)** and **852 migration knowledge items (MKIs)**.
- **72 migration concerns**, **48 Core query–case assessments**, and **180 recorded modeling decisions**.
- Final case records, concrete SMDSL models, earlier revisions, and audit histories.
- The [SMDSL Ecore metamodel](SMDSL.ecore), [cross-case structural query runner](FrozenModelQueries.java), and [audited Modeling Decision classifications](ModelingDecisionThemes_with_origins.csv).

These are results for the selected documentation corpora; they are not population estimates or claims about the quality of migration outcomes.

## Authoritative final case packages

**Use the following folders for the final evaluation data.** Other case folders retain intermediate versions and audit history; they should not be used to reproduce the reported final results.

| Migration case | Final artifact package |
| --- | --- |
| Vue 2 → Vue 3 | [Vue v11 — protocol amendment final](Vue/Vue2ToVue3_v11_protocol_amendment_final) |
| ASP.NET Framework → ASP.NET Core | [ASP.NET v10 — protocol amendment final](ASP.NET/ASPNetFrameworkToASPNetCore_v10_protocol_amendment_final) |
| Java EE 8 → Jakarta EE 9 | [Jakarta v5 — final cross-case harmony](Java/JavaEE8ToJakartaEE9_v5_final_cross_case_harmony) |
| AngularJS 1.x → Angular v17 | [Angular v6 — protocol amendment final](Angular/AngularJSToAngular_v6_protocol_amendment_final) |
| Android Support Library 28 → AndroidX 1.0 | [AndroidX v8 — protocol amendment final](Android/AndroidSupport28ToAndroidX1_v8_protocol_amendment_final) |
| Hibernate ORM 6.6 → 7.0 | [Hibernate v7 — final cross-case harmony](Hibernate/HibernateORM66To70_v7_final_cross_case_harmony) |

Each final package includes case-specific versions of the following artifacts:

| Artifact | Purpose |
| --- | --- |
| `SourceRegister*.csv` | Registered documentation locations, roles, and provenance identifiers (ESLs). |
| `MKIRecord*.csv` | Source-grounded migration assertions, semantic facets, model traces, and RA/SE classifications. |
| `MigrationConcernRecord*.csv` | Groups of related migration knowledge used for consolidation analysis. |
| `BenchmarkQueryRecord*.csv` | Core/Extended questions, evidence-derived reference answers, answerability assessments, and QSB records. |
| `ModelingDecisionRecord*.csv` | Non-trivial choices made while constructing the migration models. |
| `EvidenceRecord*.md` | Human-readable case evidence, qualifications, results, and adjudication history. |
| `Concrete Model/*.model` | Serialized concrete SMDSL model (EMF XMI). |
| `Concrete Model/*RecordAndModelValidation*.txt` | Recorded checks of the case records and concrete model. |

Some final packages also include a separate final-adjudication note. The Source Registers identify documentation URLs and sections; they should **not** be interpreted as archived, immutable copies of every original webpage.

## Evaluation terminology

- **ESL (Evidence Source Location):** a registered source section or location.
- **MKI (Migration Knowledge Item):** an independently meaningful migration assertion extracted from evidence.
- **Semantic facet:** an individual aspect of an MKI, such as a source capability, target realization, condition, prerequisite, effect, or procedure.
- **MC (Migration Concern):** a coherent grouping of migration knowledge items.
- **BQ / RAS:** a benchmark question and its evidence-derived reference answer set.
- **MD (Modeling Decision):** a recorded non-trivial representational choice.

The empirical evaluation uses five dimensions: **RA** (Representational Adequacy), **SE** (Structural Explicitness), **KC** (Knowledge Consolidation), **AQ** (Analytical Queryability), and **MJ** (Modeling Judgement). **QSB** measures the dispersion of evidence needed to answer a query; **MDD** measures recorded modeling-decision frequency. Neither is a direct measure of developer effort.

## Analytical materials

- [`ModelingDecisionThemes_with_origins.csv`](ModelingDecisionThemes_with_origins.csv) contains all 180 classified decisions. **Use `AuditThemeCode` and `AuditOriginCode` for the final researcher-approved classifications.** The `PrimaryCode` and `OriginCode` columns preserve earlier labels and must not be used to reproduce the final distributions.
- [`ModelingDecision_CodingGuide.md`](ModelingDecision_CodingGuide.md) is a researcher-reviewed adaptation of the LLM coding-audit report, including recommended coding-guide refinements. The recommendations do **not** imply that a further coding round was performed.
- [`FrozenModelQueries.java`](FrozenModelQueries.java) performs three read-only structural query demonstrations (CBQ-01, CBQ-04, and CBQ-05) against the final model files. It does not inspect the evidence records or interpret free-text rationales.
- Historical [empirical audit](Conversation%20with%20Claude%20-%20Empirical%20Evaluation%20Report%20Audit.txt), [cross-check](Conversation%20with%20Claude%20-%20Cross-check.txt), and [analytical audit](Conversation%20with%20Claude%20-%20Analytical%20Evaluation%20Report%20Audit.txt) conversations are retained for process transparency. LLM-assisted review is **not** independent human inter-rater validation.

## Reproducing the structural-query demonstrations

Requirements: **JDK 17 or later** and a local clone of this repository. The Java runner relies only on the standard JDK; no EMF installation is required for these three structural traversals.

~~~bash
git clone https://github.com/mohamadreza77/smdsl-evaluation-artifacts.git
cd smdsl-evaluation-artifacts
javac FrozenModelQueries.java

java FrozenModelQueries \
  "Vue/Vue2ToVue3_v11_protocol_amendment_final/Concrete Model/Vue2ToVue3_EvaluationCase_v11_protocol_amendment_final.model" \
  "ASP.NET/ASPNetFrameworkToASPNetCore_v10_protocol_amendment_final/Concrete Model/ASPNetFrameworkToASPNetCore_EvaluationCase_v10_protocol_amendment_final.model" \
  "Java/JavaEE8ToJakartaEE9_v5_final_cross_case_harmony/Concrete Model/JavaEE8ToJakartaEE9_EvaluationCase_v5_final_cross_case_harmony.model" \
  "Angular/AngularJSToAngular_v6_protocol_amendment_final/Concrete Model/AngularJSToAngular_EvaluationCase_v6_protocol_amendment_final.model" \
  "Android/AndroidSupport28ToAndroidX1_v8_protocol_amendment_final/Concrete Model/AndroidSupport28ToAndroidX1_EvaluationCase_v8_protocol_amendment_final.model" \
  "Hibernate/HibernateORM66To70_v7_final_cross_case_harmony/Concrete Model/HibernateORM66To70_EvaluationCase_v7_final_cross_case_harmony.model" \
  > frozen-model-queries.csv
~~~

The output is a CSV containing structurally selected model records. **It is not, by itself, a verification of semantic correctness, evidence-derived reference answers, or the full AQ assessment.** Compare the selected records with the final Benchmark Query and Evidence Records to understand the successful, incomplete, and potentially misleading retrievals.

For EMF-level inspection or validation of the concrete models, use [`SMDSL.ecore`](SMDSL.ecore) with a compatible Eclipse Modeling Framework environment.

### Ecore file and line endings

The repository's `SMDSL.ecore` is the **LF line-ending** version of the frozen metamodel. The archived development copy uses CRLF endings. Their text agrees after line-ending normalization, although their **byte-level SHA-256 hashes differ**:

| Copy | SHA-256 |
| --- | --- |
| Archived CRLF copy | `373a9bd337ee8d1c6648434da6845f90a52d7691b35da52c8d9cd0628aa06797` |
| Repository LF copy | `3ae08d54fbcf5ea223aca378713b36dc9961201b7c4431d22084122033125a46` |

This difference does not indicate a semantic change to the metamodel.

## Scope and reproducibility notes

The final packages provide the recorded evidence chains, model traces, decisions, and assessment records needed to inspect the study. However:

- Original migration documentation may have changed since the case-specific source-registration dates; not all external pages are preserved as snapshots.
- Some classifications involve researcher judgement and retrospective, documented protocol refinements.
- The query runner is a **structural demonstration**, not an EMF conformance validator and not a migration-execution engine.
- The study does not establish practitioner usability, comparative superiority, reduced migration effort, or migration correctness in deployed applications.
- The repository retains historical audit versions; choose the final folders above when reproducing reported results.

## Citation and reuse

If these artifacts support your research, please cite the associated SMDSL publication. The journal manuscript's final bibliographic details will be added after publication.

**License:** No explicit license file is currently included. Public access to the repository does not itself grant an open-source or open-data reuse license.
