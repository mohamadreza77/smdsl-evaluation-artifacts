# ASP.NET Framework → ASP.NET Core Evidence Record
## 1. Purpose and protocol
This Evidence Record (ER) is the case-level research artifact for the ASP.NET Framework → ASP.NET Core holdout case. The official Microsoft migration documentation is the reference corpus. Official source/target framework and tooling documentation corroborates framework semantics and automation claims; practitioner material is supplementary only. The ER was structured according to the finalized comparative-evaluation protocol: **corpus → ESL/MKI extraction → Migration Concerns → Core/Extended Benchmark Query reference answers → SMDSL modeling → RA/SE/KC/AQ/MO coding**.
The authoritative evidence is the source documentation, not this record. Each MKI preserves the evidence, our migration interpretation, the SMDSL representation, and the evaluation coding. The extraction is intentionally strict: a migration fact is not forced into an SMDSL construct when the construct does not closely match its semantics; partial structuralization is recorded as RA-P/SE-1 rather than hidden in a favorable classification.
**Case ID:** `ASPNET-FX-CORE`  
**Protocol version:** Report 11 comparative framework (2026-09-25 freeze)  
**Corpus retrieval date:** 2026-09-25
## 2. Source hierarchy and corpus
Evidence roles are ordered as: (1) official migration reference corpus; (2) official source-framework documentation; (3) official target-framework documentation; (4) official tooling/porting documentation; and (5) practitioner supplementary material. Practitioner observations never override official documentation.
### Official migration example
- **MS-MVCEX — Upgrade from ASP.NET MVC and Web API to ASP.NET Core MVC** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/examples/overview?view=aspnetcore-10.0
- **MS-CONFIGEX — Migrate configuration to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/examples/configuration?view=aspnetcore-10.0
### Official migration reference
- **MS-MIG-OV — Migrate from ASP.NET Framework to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/?view=aspnetcore-10.0
- **MS-MIG-START — Get started with incremental ASP.NET to ASP.NET Core migration** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/start?view=aspnetcore-10.0
- **MS-AUTH — Migrate ASP.NET Framework Authentication to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/authentication?view=aspnetcore-10.0
- **MS-CLAIMS — Migrate from static ClaimsPrincipal access** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/claimsprincipal-current?view=aspnetcore-10.0
- **MS-HOST — ASP.NET Framework HttpApplicationHost** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/hosting?view=aspnetcore-10.0
- **MS-HTTPCTX — Migrate ASP.NET Framework HttpContext to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/http-context?view=aspnetcore-10.0
- **MS-MODULES — Migrate HTTP modules to ASP.NET Core middleware** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/http-modules?view=aspnetcore-10.0
- **MS-HANDLERS — Migrate HTTP handlers to ASP.NET Core middleware** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/http-handlers?view=aspnetcore-10.0
- **MS-MKEY — Migrate ASP.NET machineKey by using System.Web adapters** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/machine-key?view=aspnetcore-10.0
- **MS-MEMBER — Migrate from ASP.NET Membership authentication to ASP.NET Core Identity** (ASP.NET Core docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/membership?view=aspnetcore-10.0
- **MS-MISC — Technical differences between ASP.NET Framework and ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/misc?view=aspnetcore-10.0
- **MS-OWIN — OWIN integration in ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/owin?view=aspnetcore-10.0
- **MS-SESSION — Migrate ASP.NET Framework Session to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/session?view=aspnetcore-10.0
- **MS-WEBAPI — Migrate from ASP.NET Web API to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/areas/webapi?view=aspnetcore-10.0
### Official migration/tooling
- **MS-TOOL — Use tooling to help migrate ASP.NET Framework to ASP.NET Core** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/migration/fx-to-core/tooling?view=aspnetcore-10.0
- **MS-PORT — Port from .NET Framework to .NET** (.NET docs): https://learn.microsoft.com/en-us/dotnet/core/porting/framework-overview
### Official migration/tooling (historical)
- **MS-UA — What is .NET Upgrade Assistant?** (.NET docs): https://learn.microsoft.com/en-us/dotnet/core/porting/upgrade-assistant-overview
### Official source framework documentation
- **MS-SOURCE — ASP.NET overview** (ASP.NET Framework guidance): https://learn.microsoft.com/en-us/aspnet/overview
- **MS-SOURCE — HTTP Handlers and HTTP Modules Overview** (ASP.NET Framework guidance): https://learn.microsoft.com/en-us/previous-versions/aspnet/bb398986%28v%3Dvs.100%29
- **MS-SOURCE — Lifecycle of an ASP.NET MVC 5 Application** (ASP.NET MVC 5): https://learn.microsoft.com/en-us/aspnet/mvc/overview/getting-started/lifecycle-of-an-aspnet-mvc-5-application
### Official target framework documentation
- **MS-CORE-MW — ASP.NET Core middleware** (ASP.NET Core 10.0 docs): https://learn.microsoft.com/en-us/aspnet/core/fundamentals/middleware/?view=aspnetcore-10.0
- **MS-TARGET — Overview of ASP.NET Core** (ASP.NET Core 10.0): https://learn.microsoft.com/en-us/aspnet/core/overview?view=aspnetcore-10.0
- **MS-TARGET — ASP.NET Core fundamentals overview** (ASP.NET Core 10.0): https://learn.microsoft.com/en-us/aspnet/core/fundamentals/?view=aspnetcore-10.0
### Practitioner supplementary
- **FCC — How to Migrate from ASP.NET Framework to ASP.NET Core** (2026 article): https://www.freecodecamp.org/news/migrate-from-asp-net-to-asp-net-core/

## 3. Corpus coverage and migration concerns
The extraction produced **141 MKIs** grouped into **12 source/domain-driven Migration Concerns**. Concern boundaries were defined from the migration problem/subsystem and official guide organization before using the model as the organizing criterion.
| Concern | MKIs | SD | MR | Consolidation |
|---|---:|---:|---:|---|
| ASP-MC-01 — Migration Strategy and Application Baseline | 12 | 5 | 1 | Strongly consolidated |
| ASP-MC-02 — Packages, Build, and Supporting Libraries | 17 | 4 | 1 | Strongly consolidated |
| ASP-MC-03 — Cross-Cutting Infrastructure and Generic Host | 14 | 3 | 1 | Strongly consolidated |
| ASP-MC-04 — Hosting, Modules, Handlers, and Middleware | 13 | 5 | 1 | Strongly consolidated |
| ASP-MC-05 — HttpContext and Current User | 15 | 8 | 1 | Strongly consolidated |
| ASP-MC-06 — Authentication, Identity, and Data Protection | 21 | 8 | 1 | Strongly consolidated |
| ASP-MC-07 — Session State | 12 | 4 | 1 | Strongly consolidated |
| ASP-MC-08 — OWIN Compatibility and Transitional Hosting | 8 | 3 | 1 | Strongly consolidated |
| ASP-MC-09 — MVC, Web API, Configuration, and Static Content | 12 | 5 | 1 | Strongly consolidated |
| ASP-MC-10 — Behavioral Runtime Differences | 3 | 1 | 1 | Single-source / not in CCR denominator |
| ASP-MC-11 — Migration Tooling and Automation | 8 | 3 | 1 | Strongly consolidated |
| ASP-MC-12 — Validation, Cleanup, and Native End State | 6 | 8 | 1 | Strongly consolidated |

## 4. SMDSL concrete-model scope
The concrete model follows the modeling style of the supplied JUnit and Spring Boot examples: hierarchical source/target features, concern-oriented top-level Mappings, typed Correspondences, automation-degree classification, ordered Strategies, ApplicabilityConditions, PreMigrationRequirements, Bridges, Preservations, and SemanticEffects.
- Source/target Feature elements (including group Features): **167**
- Top-level Mappings: **12**
- Transformation: **38**
- Bridge: **14**
- Preservation: **7**
- SemanticEffect: **19**
- PreMigrationRequirement: **5**
- ApplicabilityCondition: **13**
- FullAutomation: **5**
- OperatorHelp: **29**
- NoDirectMapping: **4**
- Strategy: **7**
- Step: **28**

### Strict modeling rules applied
- A documented alternative migration path was not collapsed into a single direct mapping simply because SMDSL lacked a first-class strategy-choice construct.
- Compatibility/coexistence mechanisms were modeled as `Bridge` only when the documentation describes a genuinely transitional mechanism.
- Removed or architecturally replaced mechanisms were not labeled direct mappings when the target requires intent-dependent redesign; `NoDirectMapping` was used conservatively.
- Behavioral differences were separated from transformations as `SemanticEffect` rather than buried inside the relation text where the metamodel supported that distinction.
- Where SMDSL only provides a typed shell around free text (for example `ApplicabilityCondition.expression`), the evaluation records partial rather than full structuralization.

## 5. Evaluation profile
### Representational Adequacy (RA)
- RA-F: **29 / 141 (20.6%)**
- RA-P: **112 / 141 (79.4%)**
- RA-T: **0 / 141 (0.0%)**
- RA-U: **0 / 141 (0.0%)**
The high RA-P proportion is deliberate under the strict coding protocol. It is driven especially by alternative-strategy choice, dependency-order semantics, detailed conditions/prerequisites, behavioral consequences, and migration-phase/end-state information whose existence can be typed but whose detailed semantics remain textual or only indirectly encoded.
### Structural Explicitness (SE)
- SE-2 first-class structured facets: **247 / 392 (63.0%)**
- SE-1 typed-shell / textual-semantics facets: **145 / 392 (37.0%)**
- SE-0 unstructured facets: **0 / 392 (0.0%)**
The strongest first-class structure appears for source/target feature relations, Bridge/cleanup, Preservation, AutomationDegree, and effect categories. Conditions, prerequisite content, step meaning, strategy-choice logic, and detailed effect semantics account for many SE-1 cases.
### Knowledge Consolidation (KC)
- Multi-source concerns: **11**
- Multi-source concerns with MR=1: **11**
- Concern Consolidation Rate: **100.0%**
- Median Source Dispersion (all concerns): **4.5 ESLs**
- Maximum Source Dispersion: **8 ESLs**
This result only establishes structural locality: it does not by itself establish human comprehensibility. A concern counts as consolidated because its MKIs are placed in one top-level Mapping, not because a user has been shown to understand it faster.
### Analytical Queryability (AQ) — frozen Core Catalogue
- AQ-D: **4 / 8**
- AQ-P: **4 / 8**
- AQ-N: **0 / 8**
- Median Core Query Synthesis Burden: **12 ESLs**
| Query | RAS size | QSB | AQ | Reason |
|---|---:|---:|---|---|
| CBQ-01 | 5 | 3 | AQ-D | Typed NoDirectMapping classifications and their sourceFeature references make the answer structurally recoverable. |
| CBQ-02 | 40 | 24 | AQ-P | ApplicabilityCondition is typed, but the detailed condition semantics are stored in expression text. |
| CBQ-03 | 10 | 7 | AQ-P | PreMigrationRequirement is typed and mandatory is structural, but the substantive requirement is primarily carried in note text. |
| CBQ-04 | 10 | 5 | AQ-D | AutomationDegree subclasses and operator references structurally distinguish full automation, operator help, and no-direct-mapping cases; tooling evidence is separately recorded. |
| CBQ-05 | 31 | 17 | AQ-D | Bridge and cleanupRequired are first-class structural information. |
| CBQ-06 | 9 | 7 | AQ-D | Preservation elements and kind structurally identify preserved migration intent. |
| CBQ-07 | 36 | 23 | AQ-P | EffectKind is typed, while the detailed consequence is generally expressed in rationale text. |
| CBQ-08 | 37 | 27 | AQ-P | Strategy/Step order is typed, but step descriptions remain textual. |
### Modeling Overhead (MO)
- Non-trivial Modeling Decisions recorded: **17**
- Modeling Decision Density: **17/141 = 0.121 decisions/MKI**
- T1 accepted-MKI-statement lower-bound protocol estimate: **41.12 minutes**.
- T2 tree-construction protocol estimate under the supplied average timings: **67.47 minutes**.
T1 is explicitly a lower bound because the extracted MKI set cannot reconstruct every sentence that was read and rejected as non-migration knowledge. T3 is not estimated for this exercise, as requested; therefore a complete AMT=(T2+T3)/N result is not reported.

## 6. Extended Benchmark Query Catalogue (ASP.NET-specific)
The following EBQs were derived from the Evidence Record and Migration Concerns before considering analyzer implementation. They target ASP.NET-specific migration phenomena that the frozen Core Catalogue does not isolate.
### ASP-EBQ-01
**Query:** Which migration-strategy choices depend on application size, production-continuity requirements, System.Web usage, or dependency complexity?  
**Answer type:** `SET<MKI × condition>`  
**RAS size:** 5 MKIs  
**QSB:** 3 ESLs  
**AQ:** AQ-P  
**Rationale:** The case exposes a documented decision guide; SMDSL can attach conditions to strategy Transformations but cannot encode a first-class alternative-strategy decision structure.
### ASP-EBQ-02
**Query:** Which coexistence mechanisms require the legacy ASP.NET Framework application to remain operational at runtime?  
**Answer type:** `SET<MKI>`  
**RAS size:** 7 MKIs  
**QSB:** 4 ESLs  
**AQ:** AQ-D  
**Rationale:** These bridges structurally identify runtime mechanisms whose function depends on the legacy application remaining available.
### ASP-EBQ-03
**Query:** Which System.Web-dependent behaviors can be temporarily retained through System.Web adapters, and what limitations or cleanup obligations accompany them?  
**Answer type:** `SET<MKI × limitation>`  
**RAS size:** 14 MKIs  
**QSB:** 9 ESLs  
**AQ:** AQ-P  
**Rationale:** Adapter-related bridges can be found structurally; limitations and performance/threading caveats remain partly textual.
### ASP-EBQ-04
**Query:** Which cross-application state concerns require shared or remote bridging, and what prerequisites select each mechanism?  
**Answer type:** `SET<MKI × prerequisite>`  
**RAS size:** 14 MKIs  
**QSB:** 7 ESLs  
**AQ:** AQ-P  
**Rationale:** Bridge types are structural but the multi-criteria decision logic and prerequisites are mostly textual conditions.
### ASP-EBQ-05
**Query:** Which request-pipeline semantics change when HttpApplication modules/handlers are re-expressed as ASP.NET Core middleware?  
**Answer type:** `SET<MKI × semantic-effect>`  
**RAS size:** 12 MKIs  
**QSB:** 4 ESLs  
**AQ:** AQ-P  
**Rationale:** Transformations and effect categories are typed, while detailed ordering/response-unwinding semantics are carried in effect rationale.
### ASP-EBQ-06
**Query:** Which migration tasks are constrained by supporting-library dependency order, and what ordering does the official guidance prescribe?  
**Answer type:** `SET<MKI × ordered-dependency-rule>`  
**RAS size:** 4 MKIs  
**QSB:** 1 ESLs  
**AQ:** AQ-P  
**Rationale:** Ordered Strategy steps can capture the prescribed sequence, but the dependency graph that justifies postorder traversal is not first-class.
### ASP-EBQ-07
**Query:** Which official migration-tool recommendations are current, historical, or deprecated, and what replacement tooling is recommended?  
**Answer type:** `SET<MKI × tool-status>`  
**RAS size:** 8 MKIs  
**QSB:** 4 ESLs  
**AQ:** AQ-P  
**Rationale:** Tooling/deprecation effects are structurally classifiable, but 'current recommendation as of date' depends on external evidence time/provenance.

## 7. Modeling decisions
A Modeling Decision is recorded only when more than one plausible SMDSL representation existed. These are evaluation data because repeated ambiguity indicates where the language demands interpretation.
### ASP-MD-001 — How should incremental and in-place migration be represented?
- **MKI(s):** ASP-MKI-002;ASP-MKI-007
- **Alternatives:** One Transformation with textual alternatives | two conditional Transformations
- **Chosen:** Two conditional Transformations
- **Rationale:** The official guide presents them as alternative paths selected by application context; separate Transformations preserve each path but SMDSL has no first-class alternative-strategy set.
- **Evidence:** ASP-ESL-002;ASP-ESL-003
- **Confidence:** High
### ASP-MD-002 — Is YARP fallback a Transformation, Preservation, or Bridge?
- **MKI(s):** ASP-MKI-009
- **Alternatives:** Transformation | Preservation | Bridge
- **Chosen:** Bridge
- **Rationale:** It is an explicitly transitional coexistence mechanism that routes unmigrated requests to the legacy app and is removed after staged migration.
- **Evidence:** ASP-ESL-005
- **Confidence:** High
### ASP-MD-003 — How should prescribed library dependency ordering be captured?
- **MKI(s):** ASP-MKI-025;ASP-MKI-026
- **Alternatives:** Feature relation | Strategy steps | free-text rationale
- **Chosen:** Strategy steps
- **Rationale:** The current metamodel has ordered Steps but no dependency graph. The postorder dependency requirement is therefore only partially structural.
- **Evidence:** ASP-ESL-008
- **Confidence:** High
### ASP-MD-004 — How should .NET Standard vs multi-targeting alternatives be represented?
- **MKI(s):** ASP-MKI-027;ASP-MKI-028
- **Alternatives:** Single target | two conditional Transformations
- **Chosen:** Two conditional Transformations
- **Rationale:** The official guidance makes .NET Standard preferable when feasible and multi-targeting/parallel targets the fallback when it is not.
- **Evidence:** ASP-ESL-008
- **Confidence:** High
### ASP-MD-005 — Is Global.asax a single direct correspondence?
- **MKI(s):** ASP-MKI-041;ASP-MKI-043
- **Alternatives:** Direct Global.asax→Program.cs | split startup/lifecycle responsibilities
- **Chosen:** Split responsibilities through Program.cs and middleware
- **Rationale:** Global.asax combines startup and request-lifecycle concerns that are distributed across Core startup and middleware.
- **Evidence:** ASP-ESL-045;ASP-ESL-029
- **Confidence:** High
### ASP-MD-006 — How should native HttpContext rewrite versus System.Web adapters be represented?
- **MKI(s):** ASP-MKI-058
- **Alternatives:** One Transformation | Transformation plus Bridge
- **Chosen:** Transformation plus Bridge
- **Rationale:** The native API is the target architecture; adapters are a temporary compatibility mechanism during incremental migration.
- **Evidence:** ASP-ESL-024;ASP-ESL-028
- **Confidence:** High
### ASP-MD-007 — Does ClaimsPrincipal.Current have one direct target?
- **MKI(s):** ASP-MKI-067;ASP-MKI-068
- **Alternatives:** Direct mapping to HttpContext.User | one-to-many NoDirectMapping
- **Chosen:** One-to-many NoDirectMapping
- **Rationale:** The appropriate target depends on call context: ControllerBase.User, HttpContext.User, explicit parameter passing, or IHttpContextAccessor.
- **Evidence:** ASP-ESL-019;ASP-ESL-020
- **Confidence:** High
### ASP-MD-008 — Is FormsAuthentication→cookie authentication a direct Transformation?
- **MKI(s):** ASP-MKI-076
- **Alternatives:** Transformation/OperatorHelp | Transformation/NoDirectMapping
- **Chosen:** Transformation with NoDirectMapping complexity
- **Rationale:** Microsoft explicitly states that FormsAuthentication has no direct Core equivalent; cookie authentication is a redesign target, not a semantically identical construct.
- **Evidence:** ASP-ESL-013
- **Confidence:** High
### ASP-MD-009 — How should the three authentication migration strategies be encoded?
- **MKI(s):** ASP-MKI-078
- **Alternatives:** One generic auth Transformation | independent native/remote/shared-cookie structures
- **Chosen:** Independent structures with conditions
- **Rationale:** Native rewrite, remote authentication, and shared cookies are context-sensitive alternatives. SMDSL lacks a first-class strategy-choice relation.
- **Evidence:** ASP-ESL-014
- **Confidence:** High
### ASP-MD-010 — Is remote authentication a Bridge?
- **MKI(s):** ASP-MKI-080;ASP-MKI-081
- **Alternatives:** Transformation | Bridge
- **Chosen:** Bridge
- **Rationale:** It keeps the Framework application operational as an authentication provider while Core is being introduced, and is a coexistence mechanism rather than a final target architecture.
- **Evidence:** ASP-ESL-016
- **Confidence:** High
### ASP-MD-011 — How should shared-cookie authentication be represented?
- **MKI(s):** ASP-MKI-084;ASP-MKI-085
- **Alternatives:** Preservation only | Bridge + Preservation
- **Chosen:** Bridge + Preservation
- **Rationale:** Shared cookies are the temporary mechanism; preserved authenticated identity is the migration intent.
- **Evidence:** ASP-ESL-018
- **Confidence:** High
### ASP-MD-012 — How should Membership→Identity schema migration be represented when similarly named fields differ semantically?
- **MKI(s):** ASP-MKI-091;ASP-MKI-092
- **Alternatives:** Direct Transformation only | Transformation + SemanticEffect
- **Chosen:** Transformation + SemanticEffect
- **Rationale:** The official Membership guidance shows schema correspondence but also warns that fields such as lockout-related values do not have identical semantics.
- **Evidence:** ASP-ESL-033
- **Confidence:** High
### ASP-MD-013 — How should native, wrapped, and remote-session strategies be represented?
- **MKI(s):** ASP-MKI-095;ASP-MKI-096
- **Alternatives:** One session Transformation | Transformation + conditional Bridges
- **Chosen:** Transformation + conditional Bridges
- **Rationale:** Native session is the final target; wrapped and remote session are distinct temporary coexistence mechanisms selected according to whether state must be shared.
- **Evidence:** ASP-ESL-038;ASP-ESL-041
- **Confidence:** High
### ASP-MD-014 — Is OWIN support a target feature or migration Bridge?
- **MKI(s):** ASP-MKI-105;ASP-MKI-109
- **Alternatives:** Ordinary target capability | Bridge
- **Chosen:** Bridge
- **Rationale:** Microsoft presents OWIN integration as a migration aid and recommends moving away from it rather than treating it as the desired long-term architecture.
- **Evidence:** ASP-ESL-035;ASP-ESL-036
- **Confidence:** High
### ASP-MD-015 — How should MVC/Web API unification be represented?
- **MKI(s):** ASP-MKI-113
- **Alternatives:** Direct one-to-one Transformation | broader relation with finer sub-transformations
- **Chosen:** Broader relation plus finer Transformations
- **Rationale:** Core unifies two Framework programming models; individual elements such as ApiController and IHttpActionResult still need separate correspondences.
- **Evidence:** ASP-ESL-042;ASP-ESL-043
- **Confidence:** High
### ASP-MD-016 — How should changing tooling recommendations affect automation classification?
- **MKI(s):** ASP-MKI-128;ASP-MKI-130
- **Alternatives:** Treat Upgrade Assistant as current operator | record deprecation and current Copilot tooling separately
- **Chosen:** Separate current and deprecated tooling evidence
- **Rationale:** Tool availability evolves independently of the underlying migration relation; automation metadata should be treated as revisable evidence.
- **Evidence:** ASP-ESL-010;ASP-ESL-011
- **Confidence:** High
### ASP-MD-017 — How should migration-phase/end-state knowledge be encoded?
- **MKI(s):** ASP-MKI-140;ASP-MKI-141
- **Alternatives:** Bridge cleanup only | Preservation/cleanup prose | new metamodel concept
- **Chosen:** Use existing cleanupRequired plus end-state Preservation; record limitation
- **Rationale:** The metamodel can encode cleanup on individual Bridges but has no first-class migration-phase/end-state construct.
- **Evidence:** ASP-ESL-024;ASP-ESL-035
- **Confidence:** Medium

## 8. Empirical observations relevant to later SMDSL evaluation
### Alternative migration strategies are not first-class
Microsoft provides explicit decision logic for incremental versus in-place migration, and similarly for authentication/session strategies. SMDSL can represent alternatives as separate conditional Transformations/Bridges, but not the fact that they form one exclusive/ordered decision structure.
### Bridge is strongly exercised
The case contains YARP fallback, System.Web adapters, remote authentication, shared cookies/data protection, wrapped/remote session, Generic Host preparation, and OWIN compatibility. These are genuine coexistence mechanisms rather than ordinary target features.
### Migration phase is only indirectly represented
The documentation repeatedly distinguishes preparation, coexistence, cleanup, and final native-Core end state. PreMigrationRequirement, Bridge.cleanupRequired, and Strategy steps cover parts of this, but there is no first-class phase/end-state structure.
### Dependency-order knowledge is only partially structural
The incremental guide prescribes migrating supporting libraries in dependency order. Ordered Steps capture the procedure, but the dependency graph and postorder relation are not represented by SMDSL.
### System.Web replacement is not a single mapping problem
HttpContext, current-principal access, authentication, session, modules, handlers, and protected state each offer different native versus adapter/bridge choices. This produces many applicability decisions rather than one Framework→Core replacement.
### Semantic effects are central, not peripheral
Pipeline ordering, response unwinding, session serialization/locking, URI decoding, request culture, request thread affinity, buffering, and remote-auth overhead are migration knowledge that would be lost in an API-renaming table.
### Automation metadata is time-sensitive
Current Microsoft guidance favors GitHub Copilot app modernization and marks .NET Upgrade Assistant deprecated. Tool support can therefore change while the migration relation remains stable; evidence date/provenance matters.
### Many-to-one conceptual unification is awkward
ASP.NET Core unifies Framework MVC and Web API concepts. The current metamodel can model component-level Transformations and group them in one Mapping, but the higher-level many-source-to-one-target unification is not first-class.
### NoDirectMapping is useful but structurally nested under Transformation
FormsAuthentication, custom authentication modules, and static principal access have no single one-to-one target. SMDSL can mark this using NoDirectMapping as the Transformation complexity, but the wrapper can appear semantically counterintuitive for a genuinely non-direct relation.
### Evidence provenance remains external
The model identifies migration structure but does not natively store the Microsoft page/section supporting each assertion. ESLs in the Evidence Record provide reproducibility without modifying the frozen metamodel.

## 9. Practitioner supplementary observations
The freeCodeCamp article is used only as supplementary practitioner triangulation. It independently emphasizes the architectural nature of the migration, dependency assessment, staged/Strangler migration, middleware/DI/configuration changes, and regression testing. Where practitioner wording simplifies target behavior, the Microsoft reference corpus controls the MKI semantics.
- **ASP-PRAC-001:** The practitioner account frames Framework→Core as an architectural migration rather than a simple package/version update. (Triangulation only)
- **ASP-PRAC-002:** The practitioner account recommends assessing codebase/dependencies before migration. (Triangulates official dependency-preparation guidance)
- **ASP-PRAC-003:** The practitioner account presents incremental/Strangler-style migration as an alternative to big-bang replacement. (Triangulates official strategy guidance)
- **ASP-PRAC-004:** The practitioner account illustrates movement from System.Web-oriented startup/configuration toward middleware, DI, and modern configuration. (Illustrative corroboration; official Microsoft semantics take precedence)
- **ASP-PRAC-005:** The practitioner account recommends migrating/testing API/controller behavior incrementally and emphasizes regression testing. (Triangulates official staged-validation guidance)
- **ASP-PRAC-006:** The practitioner account identifies unsupported dependencies and insufficient migration resources as practical reasons to defer migration. (Contextual practitioner evidence only)

## 10. Detailed MKI record
### ASP-MKI-001 — Most production ASP.NET Framework applications require a non-trivial migration rather than a simple version upgrade.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-001 — The overview explicitly characterizes the migration as non-trivial for the majority of production apps.
- **Interpretation:** Overall migration framing.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00175
- **RA:** RA-P — The degree of non-triviality is descriptive rather than structurally quantified.
- **SE:** `SRC:2;TGT:2;REL:1`
- **Observation:** A broad migration-characterization statement is representable only partly as a typed migration relation.
### ASP-MKI-002 — Incremental migration is the preferred approach for most production applications with substantial migration complexity.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-001;ASP-ESL-003 — Microsoft recommends incremental migration for most production applications because it lets teams address challenges gradually while keeping a working system.
- **Interpretation:** Primary migration strategy recommendation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — Preference rationale and context are textual conditions.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1;STEP:1`
- **Benchmark query membership:** CBQ-02;CBQ-08;ASP-EBQ-01
- **Modeling decision(s):** ASP-MD-001
### ASP-MKI-003 — Incremental migration implements the Strangler Fig pattern.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-003 — The overview explicitly defines incremental migration as an implementation of the Strangler Fig pattern.
- **Interpretation:** Architectural strategy.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-004 — Applications that must remain in production during migration should use the incremental path.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-002 — The decision guide maps 'need to stay in production during migration' to incremental migration.
- **Interpretation:** Applicability rule.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — Decision rule is stored as a free-text applicability expression.
- **SE:** `COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-01
### ASP-MKI-005 — Large production applications are better suited to incremental migration than in-place replacement.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-002 — The decision guide identifies large production apps as safer with incremental migration.
- **Interpretation:** Applicability rule.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — Size/risk threshold is not formalized.
- **SE:** `COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-01
### ASP-MKI-006 — Heavy System.Web usage or unknown/out-of-date dependencies favor incremental migration.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-002 — The decision guide maps heavy System.Web use and unknown/out-of-date dependencies to the incremental path.
- **Interpretation:** Applicability rule.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — The decision predicate remains textual.
- **SE:** `COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-01
### ASP-MKI-007 — In-place migration can be appropriate for sufficiently small applications with minimal dependencies.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-002;ASP-ESL-003 — The overview states that in-place migration can work for sufficiently small apps; the decision guide also points small/medium apps with minimal dependencies toward this path.
- **Interpretation:** Alternative migration strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00202
- **RA:** RA-P — The mutually exclusive/alternative relationship between strategies is not first-class.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-01
- **Modeling decision(s):** ASP-MD-001
### ASP-MKI-008 — For large incremental migrations, create a new ASP.NET Core application alongside the ASP.NET Framework application.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-005 — The incremental guide instructs teams to create a new Core app alongside the existing Framework app.
- **Interpretation:** Side-by-side migration architecture.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-009 — Configure the ASP.NET Core application to proxy unmigrated requests to the original application using YARP.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-005 — The incremental guide explicitly requires YARP proxying to the original application.
- **Interpretation:** Temporary coexistence mechanism.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00209
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2;CLEAN:2;STEP:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-02
- **Modeling decision(s):** ASP-MD-002
### ASP-MKI-010 — Begin incremental migration with simple, stateless endpoints.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-009 — The guide's next steps explicitly say to start small with simple stateless endpoints.
- **Interpretation:** Ordered migration strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — The endpoint-selection heuristic is textual.
- **SE:** `STEP:1;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-08
### ASP-MKI-011 — Continue migrating routes/components incrementally until the migration is complete.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-009 — The guide says to iterate and continue migrating components incrementally until completion.
- **Interpretation:** Ordered migration strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00192
- **RA:** RA-P — Completion criterion remains descriptive.
- **SE:** `STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-012 — Proxy performance should be monitored during coexistence.
- **Concern:** ASP-MC-01
- **Evidence:** ASP-ESL-009 — The guide explicitly instructs teams to watch for performance impacts from the proxy setup.
- **Interpretation:** Validation requirement / risk.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00210
- **RA:** RA-P — The quantitative performance criterion is not structurally defined.
- **SE:** `EFFECT:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-013 — An incremental migration assumes a working ASP.NET Framework application, current Visual Studio, .NET 8+ SDK, and knowledge of application dependencies.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-004 — The prerequisites list these items before beginning incremental migration.
- **Interpretation:** Pre-migration baseline.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — Individual prerequisite values are carried by textual notes rather than typed version fields.
- **SE:** `PRE:1`
- **Benchmark query membership:** CBQ-03
### ASP-MKI-014 — NuGet packages should be audited and updated to their latest compatible versions before library migration.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The technical-debt section says to review and update NuGet packages to latest compatible versions.
- **Interpretation:** Dependency update prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation;mappings
- **Model element ID(s):** _c00226;_map00186
- **RA:** RA-P — Compatibility criteria/version ranges are textual.
- **SE:** `PRE:1;STEP:1`
- **Benchmark query membership:** CBQ-03;CBQ-08
### ASP-MKI-015 — Package updates should be performed incrementally, one package at a time.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The guide instructs teams to update packages one at a time to avoid compatibility issues.
- **Interpretation:** Ordered preparation strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation;mappings
- **Model element ID(s):** _c00226;_map00186
- **RA:** RA-P — The one-at-a-time procedure is stored in textual steps.
- **SE:** `STEP:1;PRE:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-016 — The application should be tested after each package update.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — Testing after each update is explicitly required by the guide.
- **Interpretation:** Validation step.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation;mappings
- **Model element ID(s):** _c00226;_map00186
- **RA:** RA-P — Specific acceptance criteria are not structurally defined.
- **SE:** `STEP:1;EFFECT:1`
- **Benchmark query membership:** CBQ-07;CBQ-08
### ASP-MKI-017 — Breaking changes introduced by dependency updates must be addressed before continuing.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The guide notes that package updates can introduce breaking changes that must be handled.
- **Interpretation:** Preparation/validation obligation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation;mappings
- **Model element ID(s):** _c00226;_map00186
- **RA:** RA-P — Nature of breaking change is textual and package-specific.
- **SE:** `PRE:1;EFFECT:1`
- **Benchmark query membership:** CBQ-03;CBQ-07
### ASP-MKI-018 — Migrating from packages.config to PackageReference should be considered for the web application project.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The build modernization guidance recommends considering migration to PackageReference.
- **Interpretation:** Build-format modernization.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00211
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-04
### ASP-MKI-019 — Existing projects should be converted to SDK-style project files for modern .NET compatibility and tooling support.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The guide calls SDK-style conversion essential for compatibility with modern .NET projects.
- **Interpretation:** Build-format transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00213
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;PRE:1`
- **Benchmark query membership:** CBQ-03;CBQ-04;ASP-EBQ-07
### ASP-MKI-020 — Custom build scripts and CI/CD configurations should be reviewed and updated.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — Modernize Build Tools explicitly includes review/update of custom build scripts or CI/CD configurations.
- **Interpretation:** Preparation requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — Exact required changes are application-specific.
- **SE:** `PRE:1`
- **Benchmark query membership:** CBQ-03
### ASP-MKI-021 — Compiler warnings, especially deprecated-API warnings, should be fixed before deeper migration.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The code-quality section explicitly requires fixing compiler warnings, especially deprecated API warnings.
- **Interpretation:** Pre-migration cleanup.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — The concrete warning set is external to the model.
- **SE:** `PRE:1`
### ASP-MKI-022 — Dead code should be removed before deeper migration.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The guide explicitly asks to clean up unused code elements.
- **Interpretation:** Pre-migration cleanup.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — Specific code inventory is external.
- **SE:** `PRE:1`
### ASP-MKI-023 — Deprecated APIs should be replaced with modern alternatives where possible before migration.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-006 — The guide explicitly asks to update deprecated API usage where possible.
- **Interpretation:** Pre-migration cleanup.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — Replacement choice is context-specific.
- **SE:** `PRE:1;REL:1`
### ASP-MKI-024 — In an incremental migration, only supporting libraries required by the routes currently being migrated need to be upgraded.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008 — The guide explicitly says all libraries need not be upgraded at once; only route-required libraries are necessary.
- **Interpretation:** Scope/applicability rule.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176
- **RA:** RA-P — Route-to-library dependency relation is not first-class in SMDSL.
- **SE:** `COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-06
### ASP-MKI-025 — Supporting libraries must be upgraded in postorder depth-first dependency order.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008 — The guide explicitly prescribes postorder depth-first search ordering.
- **Interpretation:** Dependency-order procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176;_map00186
- **RA:** RA-P — Strategy steps can record the sequence, but the dependency graph and postorder rule are not first-class.
- **SE:** `STEP:1;REL:1`
- **Benchmark query membership:** CBQ-08;ASP-EBQ-06
- **Modeling decision(s):** ASP-MD-003
### ASP-MKI-026 — Leaf libraries should be upgraded before dependents, and the main application should be modified last.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008 — The library upgrade process explicitly starts at leaf dependencies and ends with the main Framework application.
- **Interpretation:** Dependency-order procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176;_map00186
- **RA:** RA-P — Dependency relations are not represented structurally.
- **SE:** `STEP:1`
- **Benchmark query membership:** CBQ-08;ASP-EBQ-06
- **Modeling decision(s):** ASP-MD-003
### ASP-MKI-027 — Supporting libraries should target .NET Standard 2.0 when possible to support both Framework and modern .NET during migration.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008;ASP-ESL-012 — The incremental guide recommends .NET Standard 2.0 if possible; porting guidance notes it is the last .NET Standard version supporting .NET Framework.
- **Interpretation:** Shared-library target strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00220
- **RA:** RA-P — Feasibility criterion for 'when possible' is textual.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02
- **Modeling decision(s):** ASP-MD-004
### ASP-MKI-028 — When .NET Standard 2.0 is insufficient, a supporting library can target .NET 8+ alongside .NET Framework or use a new parallel project.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008 — The guide explicitly offers multi-targeting or a new project when .NET Standard cannot be used.
- **Interpretation:** Alternative library migration strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00223
- **RA:** RA-P — Alternative-choice structure is not first-class.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02
- **Modeling decision(s):** ASP-MD-004
### ASP-MKI-029 — Shared libraries using HttpContext can remove the direct System.Web reference, add Microsoft.AspNetCore.SystemWebAdapters, and multi-target or move to .NET Standard 2.0.
- **Concern:** ASP-MC-02
- **Evidence:** ASP-ESL-008 — The incremental guide gives these concrete steps for class libraries that use HttpContext.
- **Interpretation:** Compatibility-enabled library transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00233
- **RA:** RA-P — The multi-step technical recipe is textual despite typed bridge/targets.
- **SE:** `SRC:2;TGT:2;BRIDGE:2;STEP:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-03
### ASP-MKI-030 — Cross-cutting concerns should be identified and configured before upgrading supporting libraries.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The incremental guide places cross-cutting concern work before library upgrades.
- **Interpretation:** Pre-migration planning requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — The content of each concern is not encoded in the requirement itself.
- **SE:** `PRE:1;STEP:1`
- **Benchmark query membership:** CBQ-03;CBQ-08
### ASP-MKI-031 — Session support must be planned when the Framework application uses session state.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide says to configure session support when the Framework app uses session.
- **Interpretation:** Conditional cross-cutting prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Condition expression is textual.
- **SE:** `PRE:1;COND:1`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-032 — Authentication sharing must be planned when authentication state must be shared between the old and new applications.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide explicitly identifies this condition and points to remote authentication.
- **Interpretation:** Conditional cross-cutting prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Condition semantics are textual.
- **SE:** `PRE:1;COND:1`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-033 — Logging should remain consistent across the Framework and Core applications during coexistence.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide advises a shared logging provider or log aggregation.
- **Interpretation:** Cross-cutting preservation objective.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00237
- **RA:** RA-P — Consistency criterion remains textual.
- **SE:** `PRES:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-06
### ASP-MKI-034 — Caching strategy must account for consistency between the coexisting applications.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide explicitly says to plan cache consistency for in-memory, distributed, or output caching.
- **Interpretation:** Cross-cutting migration concern.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Cache-consistency semantics are not first-class.
- **SE:** `PRE:1;COND:1`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-035 — Error handling and reporting should be made consistent across both applications.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide explicitly requires consistent error handling/reporting.
- **Interpretation:** Cross-cutting preservation objective.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Consistency semantics are textual.
- **SE:** `PRE:1;PRES:1`
- **Benchmark query membership:** CBQ-06
### ASP-MKI-036 — Configuration settings shared across the applications must be planned and managed explicitly.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide calls out shared/synchronized configuration management.
- **Interpretation:** Cross-cutting prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00239
- **RA:** RA-P — Configuration mapping content is application-specific.
- **SE:** `PRE:1;SRC:2;TGT:2`
### ASP-MKI-037 — Health monitoring should cover both applications during incremental migration.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide explicitly asks to set up monitoring and health checks for both applications.
- **Interpretation:** Cross-cutting prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Monitoring acceptance conditions are textual.
- **SE:** `PRE:1`
### ASP-MKI-038 — Legacy DI usage should be planned for migration to ASP.NET Core's built-in DI container.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-007 — The guide explicitly identifies migration from a Framework DI container to Core's built-in DI.
- **Interpretation:** Infrastructure transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00235
- **RA:** RA-P — Container-specific mapping is context-dependent.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-039 — System.Web adapters can introduce the .NET Generic Host inside an ASP.NET Framework application before the final host migration.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-022 — The hosting guide explicitly presents HttpApplicationHost as a way to bring modern host infrastructure into Framework while retaining the app.
- **Interpretation:** Temporary preparation bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00234
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05
### ASP-MKI-040 — The Generic Host can provide modern dependency injection inside an ASP.NET Framework application.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-022;ASP-ESL-023 — The hosting guide states that System.Web adapters enable modern DI and can inject registered services into MVC/Web API/handlers.
- **Interpretation:** Infrastructure bridge/transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00235
- **RA:** RA-P — The gradual coexistence relationship is partly textual.
- **SE:** `SRC:2;TGT:2;REL:2;BRIDGE:2`
- **Benchmark query membership:** CBQ-05
### ASP-MKI-041 — The Generic Host can provide Microsoft.Extensions.Logging inside the Framework application.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-023 — The hosting guide explicitly documents Microsoft.Extensions.Logging integration.
- **Interpretation:** Logging modernization.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00237
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
- **Modeling decision(s):** ASP-MD-005
### ASP-MKI-042 — The Generic Host can provide modern .NET configuration sources while also exposing legacy AppSettings and ConnectionStrings for compatibility.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-023 — The hosting guide documents JSON/environment configuration and compatibility with legacy appSettings/connectionStrings.
- **Interpretation:** Configuration bridge and transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00177
- **RA:** RA-P — Exact precedence/merging semantics are not structurally represented.
- **SE:** `SRC:2;TGT:2;BRIDGE:2;PRES:2`
- **Benchmark query membership:** CBQ-05;CBQ-06
### ASP-MKI-043 — Existing Framework-specific DI integration hooks should be replaced with the current dependency-injection pattern.
- **Concern:** ASP-MC-03
- **Evidence:** ASP-ESL-023 — The hosting guide says existing overrides/integrations for WebForms/MVC/WebAPI DI must be updated.
- **Interpretation:** DI transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00235
- **RA:** RA-P — Concrete old container/hook is application-specific.
- **SE:** `SRC:2;TGT:2;REL:2`
- **Modeling decision(s):** ASP-MD-005
### ASP-MKI-044 — ASP.NET Framework HTTP modules implement IHttpModule, run for requests, can short-circuit, modify responses, and are configured in Web.config.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029;ASP-ESL-047 — Official source and migration docs characterize modules as request-pipeline components configured in Web.config.
- **Interpretation:** Source capability characterization.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00244
- **RA:** RA-P — The complete source lifecycle semantics are partly descriptive.
- **SE:** `SRC:2;REL:1`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-045 — HTTP module execution order is driven by HttpApplication events and, within an event, Web.config registration order.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029 — The module migration guide explicitly states these ordering rules.
- **Interpretation:** Source pipeline semantics.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00255
- **RA:** RA-P — Event/ordering semantics are recorded in effect rationale rather than executable structure.
- **SE:** `EFFECT:1;SRC:2`
- **Benchmark query membership:** CBQ-07;ASP-EBQ-05
### ASP-MKI-046 — ASP.NET Core middleware replaces the role of HTTP modules.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029 — The guide explicitly says the roles of modules are taken over by middleware.
- **Interpretation:** Architectural transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00244
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-047 — Middleware is configured in code rather than in Web.config.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029 — The module migration page explicitly states code-based configuration.
- **Interpretation:** Configuration transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00253
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-048 — Middleware can branch on URL, headers, query strings, and other request data.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029;ASP-ESL-031 — The guide and target middleware docs describe branching based on request data.
- **Interpretation:** Target capability / migration realization.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00251
- **RA:** RA-P — The exact branch predicate is textual.
- **SE:** `TGT:2;REL:1`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-049 — Middleware request order follows insertion order, unlike module order based mainly on HttpApplication events.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029 — The migration guide explicitly contrasts insertion order with event-based module order.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00255
- **RA:** RA-P — Ordering change is captured by effect kind plus textual rationale.
- **SE:** `EFFECT:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-07;ASP-EBQ-05
### ASP-MKI-050 — Middleware response processing occurs in reverse request order, while modules use the same event order for request and response processing.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029 — The guide explicitly describes reverse middleware response order.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00255
- **RA:** RA-P — The directionality semantics are textual.
- **SE:** `EFFECT:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-07;ASP-EBQ-05
### ASP-MKI-051 — Middleware can short-circuit by not invoking the next middleware delegate.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029;ASP-ESL-031 — Both migration and target docs define middleware short-circuiting this way.
- **Interpretation:** Target request-pipeline behavior.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00244
- **RA:** RA-P — Control-flow detail is in textual strategy.
- **SE:** `TGT:2;STEP:1`
- **Benchmark query membership:** CBQ-08;ASP-EBQ-05
### ASP-MKI-052 — ASP.NET Framework HTTP handlers implement IHttpHandler, handle selected requests such as file names/extensions, and are configured in Web.config.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-030;ASP-ESL-047 — Official docs describe handlers as endpoint-specific request processors configured in Web.config.
- **Interpretation:** Source capability characterization.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00251
- **RA:** RA-P — Selection semantics are textual.
- **SE:** `SRC:2;REL:1`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-053 — ASP.NET Core middleware replaces the role of HTTP handlers.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-030 — The handler migration guide explicitly says the roles of handlers are taken over by middleware.
- **Interpretation:** Architectural transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00251
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
- **Benchmark query membership:** ASP-EBQ-05
### ASP-MKI-054 — Handler selection rules should be translated into pipeline branches or terminal middleware.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-030 — The guide explains that request selection can be expressed with middleware branching.
- **Interpretation:** Migration procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00251
- **RA:** RA-P — Branching predicates remain textual.
- **SE:** `STEP:1;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-08;ASP-EBQ-05
### ASP-MKI-055 — Global.asax application lifecycle and most Web.config application-pipeline configuration do not carry over as such to ASP.NET Core.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-029;ASP-ESL-030;ASP-ESL-042 — Migration docs state Global.asax/application lifecycle is gone and Program.cs/code configuration takes over.
- **Interpretation:** Architectural transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00242
- **RA:** RA-P — There is no single one-to-one target for all lifecycle events.
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-056 — Middleware ordering is critical for security, performance, and functionality.
- **Concern:** ASP-MC-04
- **Evidence:** ASP-ESL-031 — The target middleware documentation explicitly states ordering is critical.
- **Interpretation:** Validation requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00256
- **RA:** RA-P — Correct order depends on concrete middleware set.
- **SE:** `EFFECT:1;STEP:1`
- **Benchmark query membership:** CBQ-07;CBQ-08;ASP-EBQ-05
### ASP-MKI-057 — System.Web.HttpContext and Microsoft.AspNetCore.Http.HttpContext are fundamentally different implementations, so HttpContext code cannot simply be moved unchanged.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-024 — The migration guide explicitly states the implementations and approaches differ.
- **Interpretation:** Core context transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00257
- **RA:** RA-P — The detailed API-difference set is larger than one structural relation.
- **SE:** `SRC:2;TGT:2;REL:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-058 — HttpContext migration has two main approaches: native rewrite or System.Web adapters.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-024 — The migration strategy section explicitly defines these two approaches.
- **Interpretation:** Alternative strategy choice.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge;Transformation
- **Model element ID(s):** _b00264;_c00257
- **RA:** RA-P — Alternative-choice/decision-tree semantics are textual.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02
- **Modeling decision(s):** ASP-MD-006
### ASP-MKI-059 — Native ASP.NET Core HttpContext is preferred for best long-term performance and maintainability.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-024 — The guide explicitly describes native Core as the preferred long-term target for most applications.
- **Interpretation:** Strategy preference.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00257
- **RA:** RA-P — Preference rationale is textual.
- **SE:** `COND:1;TGT:2`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-060 — System.Web adapters are appropriate for incremental migration with extensive HttpContext use in shared libraries.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-024;ASP-ESL-028 — The guide explicitly recommends adapters for extensive shared-code HttpContext usage and incremental migration.
- **Interpretation:** Bridge applicability.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00264
- **RA:** RA-P — Eligibility rule is textual.
- **SE:** `BRIDGE:2;COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;CBQ-05;ASP-EBQ-03
### ASP-MKI-061 — Request streams are not always seekable or fully buffered in ASP.NET Core by default; endpoints can opt into prebuffering to emulate Framework behavior.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-025 — The HttpContext guide documents prebuffering metadata/attributes for Framework-like request buffering.
- **Interpretation:** Behavioral semantic effect and compatibility option.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00277
- **RA:** RA-P — Exact stream semantics and opt-in metadata details are textual.
- **SE:** `EFFECT:1;TGT:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
### ASP-MKI-062 — Some Framework response APIs require response buffering; ASP.NET Core endpoints must opt into buffering to support analogous behavior.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-025 — The guide lists response APIs and BufferResponseStream-style opt-in behavior.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00278
- **RA:** RA-P — Affected API set and buffer semantics remain textual.
- **SE:** `EFFECT:1;TGT:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
### ASP-MKI-063 — HttpRequest.Url/RawUrl maps to a combination of ASP.NET Core request properties or GetDisplayUrl rather than one identical property.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-026 — The guide maps the Framework URL APIs to multiple Core request properties/GetDisplayUrl.
- **Interpretation:** One-to-many API transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00266
- **RA:** RA-P — The combination/assembly rule is represented as text.
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-064 — HttpRequest.InputStream maps to HttpRequest.Body, but request bodies generally cannot be read repeatedly without buffering.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-026 — The guide maps InputStream to Body and warns it can only be read once per request in the shown scenario.
- **Interpretation:** API transformation plus semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00268
- **RA:** RA-P — Single-read constraint is textual effect detail.
- **SE:** `SRC:2;TGT:2;REL:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-065 — Framework response output maps to asynchronous response writing, and response headers/cookies may need OnStarting callbacks before the response starts.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-027 — The guide maps Output to WriteAsync and documents callback patterns for headers/cookies.
- **Interpretation:** API and lifecycle transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00270
- **RA:** RA-P — Callback ordering semantics are textual.
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-066 — ClaimsPrincipal.Current and Thread.CurrentPrincipal are populated automatically in Framework but are not set by default in ASP.NET Core.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-019 — The static-principal guide explicitly contrasts automatic Framework context management with Core's HttpContext.User model.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00272
- **RA:** RA-P — Default-state semantics are represented via effect rationale.
- **SE:** `SRC:2;TGT:2;EFFECT:1`
- **Benchmark query membership:** CBQ-01;CBQ-07
### ASP-MKI-067 — Native Core alternatives for current user access include ControllerBase.User, HttpContext.User, passing ClaimsPrincipal explicitly, or IHttpContextAccessor.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-020 — The guide lists these native access patterns.
- **Interpretation:** One-to-many target realization.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00272
- **RA:** RA-P — The choice among alternatives depends on call context and remains textual.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-01;CBQ-02
- **Modeling decision(s):** ASP-MD-007
### ASP-MKI-068 — IHttpContextAccessor is a workaround for places where direct user passing is difficult and is not the preferred pattern when direct access is feasible.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-020 — The guide explicitly calls IHttpContextAccessor a workaround and prefers more direct options.
- **Interpretation:** Applicability/preference rule.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00272
- **RA:** RA-P — Preference and context are textual.
- **SE:** `COND:1`
- **Benchmark query membership:** CBQ-01;CBQ-02
- **Modeling decision(s):** ASP-MD-007
### ASP-MKI-069 — System.Web adapters can temporarily enable ClaimsPrincipal.Current and Thread.CurrentPrincipal in ASP.NET Core.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-021 — The guide explicitly says adapters can enable both static principal properties.
- **Interpretation:** Temporary compatibility bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00276
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05;ASP-EBQ-03
### ASP-MKI-070 — Adapter-based static principal support requires endpoint metadata such as SetThreadCurrentPrincipal.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-021 — The guide explicitly requires endpoint annotation/metadata.
- **Interpretation:** Conditional bridge procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00276
- **RA:** RA-P — Metadata placement requirement is textual.
- **SE:** `BRIDGE:2;COND:1;STEP:1`
- **Benchmark query membership:** CBQ-02;CBQ-05;CBQ-08;ASP-EBQ-03
### ASP-MKI-071 — Static-principal compatibility through adapters adds overhead, has threading caveats, and should be temporary.
- **Concern:** ASP-MC-05
- **Evidence:** ASP-ESL-021 — The guide lists performance overhead, lack of thread safety in all scenarios, and says it should be temporary.
- **Interpretation:** Bridge semantic effects.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00279
- **RA:** RA-P — The specific overhead/threading semantics are textual.
- **SE:** `EFFECT:1;BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05;CBQ-07;ASP-EBQ-03
### ASP-MKI-072 — ASP.NET Framework authentication is tightly integrated with System.Web modules, whereas ASP.NET Core authentication is middleware/handler based with explicit configuration and DI.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The authentication guide explicitly contrasts the architectures.
- **Interpretation:** Architectural semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00280
- **RA:** RA-P — Architectural difference is summarized in textual rationale.
- **SE:** `SRC:2;TGT:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-073 — OWIN cookie authentication maps conceptually to ASP.NET Core CookieAuthentication, but cookie format, encryption keys, and configuration differ.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The authentication guide explicitly lists these differences.
- **Interpretation:** Authentication transformation with semantic/config effects.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00281
- **RA:** RA-P — Cookie/data-protection details are textual.
- **SE:** `SRC:2;TGT:2;REL:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-074 — JWT bearer authentication commonly implemented through OWIN/custom modules should move to ASP.NET Core JwtBearer authentication with changed validation/registration.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The guide explicitly maps JWT scenarios to Core JwtBearer and notes validation/registration differences.
- **Interpretation:** Authentication transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00283
- **RA:** RA-P — Validation-parameter mapping is textual.
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-075 — Windows authentication moves from built-in IIS integration assumptions to explicit ASP.NET Core configuration and may require hosting-model changes.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The authentication guide explicitly states this.
- **Interpretation:** Authentication transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00285
- **RA:** RA-P — Hosting-specific setup is textual.
- **SE:** `SRC:2;TGT:2;REL:2;COND:1`
- **Benchmark query membership:** CBQ-02
### ASP-MKI-076 — FormsAuthentication has no direct ASP.NET Core equivalent and requires migration to cookie authentication.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The guide explicitly says there is no direct equivalent and a complete auth-system rewrite is needed.
- **Interpretation:** No-direct mapping with cookie approximation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00287
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;AUTO:2`
- **Benchmark query membership:** CBQ-01;CBQ-04
- **Modeling decision(s):** ASP-MD-008
### ASP-MKI-077 — Custom authentication implemented as IHttpModule requires an architectural redesign as custom middleware or an authentication handler.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-013 — The guide explicitly describes a complete architecture change from modules to middleware/handlers.
- **Interpretation:** No-direct mapping / redesign.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00289
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;AUTO:2`
- **Benchmark query membership:** CBQ-01;CBQ-04
### ASP-MKI-078 — Authentication migration has three main approaches: complete native rewrite, remote authentication, or shared-cookie authentication.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-014 — The guide explicitly enumerates three approaches.
- **Interpretation:** Alternative strategy set.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00180
- **RA:** RA-P — Alternative-strategy set and decision tree are not first-class.
- **SE:** `REL:1;COND:1`
- **Benchmark query membership:** CBQ-02
- **Modeling decision(s):** ASP-MD-009
### ASP-MKI-079 — Native ASP.NET Core authentication provides the best long-term performance/maintainability but requires rewriting authentication code.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-015 — The complete-rewrite section explicitly describes this trade-off.
- **Interpretation:** Strategy preference.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00180
- **RA:** RA-P — Trade-off is textual.
- **SE:** `COND:1;EFFECT:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
### ASP-MKI-080 — Remote authentication lets the ASP.NET Core app delegate identity establishment to the ASP.NET Framework app via System.Web adapters.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-016 — The guide explicitly defines remote authentication this way.
- **Interpretation:** Runtime compatibility bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00291
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
- **Modeling decision(s):** ASP-MD-010
### ASP-MKI-081 — Remote authentication forwards selected headers to an authentication endpoint and returns a serialized ClaimsPrincipal or failure status.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-016 — The remote-auth design section documents this request/response exchange.
- **Interpretation:** Bridge procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00291
- **RA:** RA-P — Protocol details are represented in textual steps.
- **SE:** `BRIDGE:2;STEP:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
- **Modeling decision(s):** ASP-MD-010
### ASP-MKI-082 — Remote authentication introduces extra HTTP-call overhead, a network dependency, more complex debugging, and requires both applications to run.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-016 — The pros/cons table explicitly lists these costs.
- **Interpretation:** Bridge semantic effect/risk.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00293
- **RA:** RA-P — Risk details are textual.
- **SE:** `BRIDGE:2;EFFECT:1`
- **Benchmark query membership:** CBQ-05;CBQ-07
### ASP-MKI-083 — Remote authentication does not support Windows Authentication in the documented feature; Windows auth should instead be configured in ASP.NET Core.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-017 — The known limitations section explicitly states this.
- **Interpretation:** Applicability limitation.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00291
- **RA:** RA-P — Unsupported subtype is stored as condition text.
- **SE:** `COND:1;BRIDGE:2`
- **Benchmark query membership:** CBQ-02;CBQ-03;CBQ-05;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
### ASP-MKI-084 — With remote authentication, login/logout and other user-management actions still need to be routed through the ASP.NET Framework application.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-017 — The known limitations section explicitly states user-management actions remain in the Framework app.
- **Interpretation:** Bridge limitation.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00291
- **RA:** RA-P — Operational routing constraint is textual.
- **SE:** `COND:1;BRIDGE:2;STEP:1`
- **Benchmark query membership:** CBQ-02;CBQ-05;CBQ-08;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
- **Modeling decision(s):** ASP-MD-011
### ASP-MKI-085 — When remote authentication is combined with YARP fallback, fallback requests should not trigger remote authentication again.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-017 — The guide warns about unnecessary recursive/extra remote-auth calls during fallback.
- **Interpretation:** Validation requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00294
- **RA:** RA-P — Middleware/routing condition remains textual.
- **SE:** `EFFECT:1;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
- **Modeling decision(s):** ASP-MD-011
### ASP-MKI-086 — Shared-cookie authentication is applicable when the Framework app already uses Microsoft.Owin cookie authentication and compatible data-protection settings can be established.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-018 — The shared-cookie section states these prerequisites.
- **Interpretation:** Conditional runtime bridge.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00295
- **RA:** RA-P — Eligibility predicates are textual.
- **SE:** `BRIDGE:2;COND:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-02;CBQ-05;ASP-EBQ-04
### ASP-MKI-087 — Shared-cookie authentication requires matching cookie name/domain, compatible middleware, and shared data-protection keys.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-018 — The guide explicitly lists these configuration requirements.
- **Interpretation:** Bridge procedure/prerequisites.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00295
- **RA:** RA-P — Specific matching configuration is textual.
- **SE:** `BRIDGE:2;STEP:1;PRE:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-04
### ASP-MKI-088 — Shared cookies let both apps recognize the same identity and sign users out, while sign-in should normally be owned by the app connected to the relevant user database.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-018 — The guide explicitly describes these capabilities/limitations.
- **Interpretation:** Preservation plus limitation.
- **Model status / construct(s):** PARTIALLY_MODELED / Preservation
- **Model element ID(s):** _pr00297
- **RA:** RA-P — Sign-in ownership limitation is textual.
- **SE:** `PRES:2;COND:1;BRIDGE:2`
- **Benchmark query membership:** CBQ-02;CBQ-05;CBQ-06;ASP-EBQ-04
### ASP-MKI-089 — Framework machineKey-era protected values can be bridged to ASP.NET Core data protection by configuring System.Web adapters and compatible protection settings.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-032 — The machineKey migration page explicitly describes configuring Framework and Core for compatible protection.
- **Interpretation:** Data-protection compatibility bridge.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00298
- **RA:** RA-P — Exact key/protector configuration remains textual.
- **SE:** `SRC:2;TGT:2;BRIDGE:2;STEP:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-03;ASP-EBQ-04
### ASP-MKI-090 — ASP.NET Membership schema must be migrated to the ASP.NET Core Identity schema rather than reused unchanged.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-033 — The Membership migration guide explicitly says Membership data must move to Identity tables.
- **Interpretation:** Identity schema transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00299
- **RA:** RA-P — Field-level mapping semantics are too detailed for one typed relation.
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-091 — Membership and ASP.NET Core Identity have substantially different schemas even though Users and Roles remain key concepts.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-033 — The guide explicitly notes substantial pattern/schema differences and provides mapping tables.
- **Interpretation:** Semantic/structural effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00301
- **RA:** RA-P — Schema-difference details are textual.
- **SE:** `EFFECT:1;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-07
- **Modeling decision(s):** ASP-MD-012
### ASP-MKI-092 — Membership IsLockedOut does not map directly to Identity LockoutEnabled; applications enabling failed-login lockout must set the appropriate target behavior explicitly.
- **Concern:** ASP-MC-06
- **Evidence:** ASP-ESL-033 — The guide explicitly explains the different lockout semantics.
- **Interpretation:** No-direct field mapping / semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00301
- **RA:** RA-P — Exact state-transition semantics are textual.
- **SE:** `SRC:2;TGT:2;REL:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
- **Modeling decision(s):** ASP-MD-012
### ASP-MKI-093 — ASP.NET Framework automatically serializes many session objects, while ASP.NET Core requires explicit/manual serialization and stores session data as bytes.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-038 — The session migration guide explicitly contrasts serialization behavior.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00302
- **RA:** RA-P — Serialization semantics are represented through effect rationale.
- **SE:** `SRC:2;TGT:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-094 — ASP.NET Framework locks session usage so requests in a session are serialized, whereas ASP.NET Core gives no equivalent session-locking guarantee.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-038 — The guide explicitly contrasts locking guarantees.
- **Interpretation:** Behavioral semantic effect/risk.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00310
- **RA:** RA-P — Concurrency semantics are textual.
- **SE:** `SRC:2;TGT:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-095 — Session migration has three principal strategies: native Core rewrite, incremental separate sessions, or incremental shared sessions.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-038 — The guide explicitly enumerates these strategies.
- **Interpretation:** Alternative strategy set.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00181
- **RA:** RA-P — Alternative-strategy set/decision tree is not first-class.
- **SE:** `REL:1;COND:1`
- **Benchmark query membership:** CBQ-02;ASP-EBQ-04
- **Modeling decision(s):** ASP-MD-013
### ASP-MKI-096 — When both applications need the same session data, use remote app session; when they do not, wrapped ASP.NET Core session is an incremental option.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-038;ASP-ESL-041 — The session decision guide explicitly maps shared-state need to remote session and no-sharing to wrapped session.
- **Interpretation:** Conditional strategy choice.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00181
- **RA:** RA-P — Decision tree is represented through textual conditions.
- **SE:** `COND:1;BRIDGE:2`
- **Benchmark query membership:** CBQ-02;CBQ-05;ASP-EBQ-04
- **Modeling decision(s):** ASP-MD-013
### ASP-MKI-097 — Native Core session requires replacing Framework Session indexer usage with ASP.NET Core session APIs.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-039 — The guide gives direct examples replacing Session['key'] with GetString/SetString style calls.
- **Interpretation:** API transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00302
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-098 — Complex session objects require explicit serialization/deserialization in ASP.NET Core.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-039 — The guide explicitly requires explicit serialization for complex objects.
- **Interpretation:** Behavioral/procedure transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00302
- **RA:** RA-P — Serializer/type details are textual.
- **SE:** `STEP:1;EFFECT:1`
- **Benchmark query membership:** CBQ-07;CBQ-08
### ASP-MKI-099 — Null values and type conversion must be handled explicitly in native ASP.NET Core session code.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-039 — The guide explicitly says to handle null values because there is no automatic type conversion.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00302
- **RA:** RA-P — Specific null/type behavior is textual.
- **SE:** `EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-100 — System.Web-adapter session serialization requires known session keys/types to be registered; missing registrations prevent access.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-040 — The guide explicitly documents RegisterKey<T> and states missing registrations cause errors.
- **Interpretation:** Bridge prerequisite/validation rule.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00311
- **RA:** RA-P — Key/type schema is not first-class.
- **SE:** `BRIDGE:2;PRE:1;EFFECT:1`
- **Benchmark query membership:** CBQ-03;CBQ-05;CBQ-07;ASP-EBQ-03
### ASP-MKI-101 — Wrapped ASP.NET Core session is suitable when migrated components do not need to share session data with the legacy app.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-041 — The guide explicitly states this applicability condition.
- **Interpretation:** Conditional bridge.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00311
- **RA:** RA-P — Eligibility condition is textual.
- **SE:** `BRIDGE:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-05;ASP-EBQ-03;ASP-EBQ-04
### ASP-MKI-102 — Remote app session is suitable when Framework and Core must share session data during incremental migration.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-041 — The guide explicitly defines this use case.
- **Interpretation:** Runtime bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00313
- **RA:** RA-F
- **SE:** `BRIDGE:2;SRC:2;TGT:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
### ASP-MKI-103 — Remote session works by exposing a session endpoint on the ASP.NET Framework application and configuring the Core app as a remote client.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-041 — The guide explicitly describes the remote session communication architecture.
- **Interpretation:** Bridge procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00313
- **RA:** RA-P — Protocol details are textual strategy steps.
- **SE:** `BRIDGE:2;STEP:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-02;ASP-EBQ-03;ASP-EBQ-04
### ASP-MKI-104 — Native-session migration should include tests for serialization, cross-request behavior, and concurrent session access.
- **Concern:** ASP-MC-07
- **Evidence:** ASP-ESL-039 — The guide explicitly recommends unit/integration/load testing of these aspects.
- **Interpretation:** Validation procedure.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00315
- **RA:** RA-P — Test oracle and acceptance thresholds are textual.
- **SE:** `STEP:1;EFFECT:1`
- **Benchmark query membership:** CBQ-07;CBQ-08
### ASP-MKI-105 — Microsoft.AspNetCore.SystemWebAdapters.Owin allows ASP.NET Core to run OWIN middleware during migration.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-035 — The OWIN migration page explicitly states this purpose.
- **Interpretation:** Compatibility bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00316
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05
- **Modeling decision(s):** ASP-MD-014
### ASP-MKI-106 — OWIN integration is intended as a migration aid and should not remain the long-term end state.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-035 — The guide explicitly recommends using Framework code on Core only as part of migration and not staying in the state too long.
- **Interpretation:** Bridge cleanup obligation.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00316
- **RA:** RA-F
- **SE:** `BRIDGE:2;CLEAN:2`
- **Benchmark query membership:** CBQ-05
### ASP-MKI-107 — Some Framework-era packages must be manually upgraded before they can participate in OWIN-based migration; the guide specifically calls out a minimum Entity Framework version.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-035 — The OWIN page warns about package compatibility and calls out EntityFramework >= 6.5.1 for best modern-.NET support.
- **Interpretation:** Dependency prerequisite.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00182
- **RA:** RA-P — Package/version rule is textual.
- **SE:** `PRE:1`
- **Benchmark query membership:** CBQ-03
### ASP-MKI-108 — OWIN migration can preserve existing middleware temporarily while components are moved gradually.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-035 — The page lists middleware preservation and gradual migration as benefits.
- **Interpretation:** Temporary preservation.
- **Model status / construct(s):** MODELED / Preservation
- **Model element ID(s):** _pr00318
- **RA:** RA-F
- **SE:** `PRES:2;BRIDGE:2`
- **Benchmark query membership:** CBQ-05;CBQ-06
### ASP-MKI-109 — OWIN integration offers three patterns: OWIN pipeline as Core middleware, OWIN as an authentication handler, or OWIN within emulated HttpApplication events.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-036 — The guide explicitly enumerates three integration patterns.
- **Interpretation:** Alternative bridge patterns.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00182
- **RA:** RA-P — Alternative-pattern set is textual rather than first-class.
- **SE:** `BRIDGE:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-05
- **Modeling decision(s):** ASP-MD-014
### ASP-MKI-110 — Using OWIN as main-pipeline middleware is appropriate when the application does not depend on HttpApplication events and is gradually moving toward Core patterns.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-036 — The guide gives these conditions for the main-pipeline pattern.
- **Interpretation:** Pattern applicability.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00316
- **RA:** RA-P — Applicability predicate is textual.
- **SE:** `COND:1;BRIDGE:2`
- **Benchmark query membership:** CBQ-02;CBQ-05
### ASP-MKI-111 — OWIN authentication middleware can be hosted as an ASP.NET Core authentication handler to preserve existing authentication logic during migration.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-036 — The guide explicitly documents AddOwinAuthentication integration.
- **Interpretation:** Authentication bridge.
- **Model status / construct(s):** MODELED / Bridge
- **Model element ID(s):** _b00319
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;BRIDGE:2`
- **Benchmark query membership:** CBQ-05
### ASP-MKI-112 — ASP.NET Framework Identity using OWIN can bridge to Core data protection through compatible ApplicationName/key storage and AspNetTicketDataFormat/DataProtectorShim.
- **Concern:** ASP-MC-08
- **Evidence:** ASP-ESL-037 — The OWIN guide lists these configuration points for Identity compatibility.
- **Interpretation:** Identity/data protection bridge.
- **Model status / construct(s):** PARTIALLY_MODELED / Bridge
- **Model element ID(s):** _b00320
- **RA:** RA-P — Exact key storage/application name configuration remains textual.
- **SE:** `BRIDGE:2;STEP:1;PRE:1`
- **Benchmark query membership:** CBQ-05;CBQ-08;ASP-EBQ-04
### ASP-MKI-113 — ASP.NET Core unifies the ASP.NET Framework MVC and Web API programming models into ASP.NET Core MVC.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-042 — The Web API migration guide explicitly states this unification.
- **Interpretation:** Architectural target consolidation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00322
- **RA:** RA-P — Unification is a target architecture fact rather than a one-to-one source relation.
- **SE:** `SRC:2;TGT:2;REL:1`
- **Modeling decision(s):** ASP-MD-015
### ASP-MKI-114 — ASP.NET Core Web API does not use App_Start or Global.asax; Program.cs performs application startup tasks.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-042 — The Web API migration guide explicitly states this.
- **Interpretation:** Startup transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00242
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-115 — Framework ApiController is replaced by ASP.NET Core ControllerBase for API controllers.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-043 — The migration guide explicitly instructs changing ApiController to ControllerBase.
- **Interpretation:** Controller transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00324
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-116 — System.Web.Http imports are removed in ASP.NET Core API controllers and Microsoft.AspNetCore.Mvc APIs are used instead.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-043 — The guide explicitly removes System.Web.Http and adds Microsoft.AspNetCore.Mvc.
- **Interpretation:** Namespace/API transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00326
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-117 — IHttpActionResult return types migrate to ASP.NET Core action result types such as ActionResult<T>.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-043 — The guide explicitly changes IHttpActionResult to ActionResult<Product> in the sample.
- **Interpretation:** API transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00328
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2`
### ASP-MKI-118 — Migrated API controllers use ASP.NET Core routing attributes such as Route, ApiController, and HttpGet; ApiController makes attribute routing required.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-043 — The guide explicitly adds these attributes and explains the attribute-routing requirement.
- **Interpretation:** Routing transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00330
- **RA:** RA-P — Route patterns and conventions are textual/model-specific.
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-119 — Basic MVC controller methods and Razor views can often be copied into the Core project, but surrounding framework infrastructure still changes.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-044 — The MVC example copies controller methods and view files, while separately migrating startup/static content/configuration.
- **Interpretation:** Partial syntactic preservation.
- **Model status / construct(s):** PARTIALLY_MODELED / Preservation
- **Model element ID(s):** _pr00338
- **RA:** RA-P — Exactly which controllers/views remain unchanged is application-specific.
- **SE:** `PRES:2;SRC:2;TGT:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-06
### ASP-MKI-120 — ASP.NET MVC ActionResult can remain temporarily because it implements IActionResult, even though Core convention commonly uses IActionResult.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-044 — The official example explicitly says the return type need not change immediately for copied MVC actions.
- **Interpretation:** Syntactic preservation.
- **Model status / construct(s):** MODELED / Preservation
- **Model element ID(s):** _pr00339
- **RA:** RA-F
- **SE:** `PRES:2;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-06
### ASP-MKI-121 — Static files move from the web project root/intermixed layout to ASP.NET Core's web-root directory, commonly wwwroot.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-044 — The MVC migration example explicitly instructs copying static content to wwwroot.
- **Interpretation:** Project-layout transformation.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00336
- **RA:** RA-F
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-122 — ASP.NET Core application features such as MVC, static files, and routing are explicitly registered through services and middleware.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-044;ASP-ESL-050 — The example and target fundamentals show opt-in registration in Program.cs.
- **Interpretation:** Startup/pipeline transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00183
- **RA:** RA-P — Exact feature registration depends on application.
- **SE:** `TGT:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-123 — Application configuration moves from Framework web.config-centric access to the ASP.NET Core configuration system integrated with application startup.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-045 — The configuration migration page explicitly describes this change.
- **Interpretation:** Configuration transformation.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00239
- **RA:** RA-P — Provider selection and key remapping are application-specific.
- **SE:** `SRC:2;TGT:2;REL:2;STEP:1`
- **Benchmark query membership:** CBQ-08
### ASP-MKI-124 — Uncaught ASP.NET Core exceptions normally produce HTTP 500 responses without detailed server information in the response.
- **Concern:** ASP-MC-09
- **Evidence:** ASP-ESL-044 — The MVC migration example notes this default behavior.
- **Interpretation:** Behavioral/security semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00340
- **RA:** RA-P — Environment-specific exception handling is textual.
- **SE:** `EFFECT:1;TGT:2`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-125 — ASP.NET Framework and ASP.NET Core differ in URI decoding of encoded slash and backslash characters.
- **Concern:** ASP-MC-10
- **Evidence:** ASP-ESL-034 — The technical-differences page gives an explicit comparison table.
- **Interpretation:** Behavioral semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00341
- **RA:** RA-P — Character-level decoding table is textual.
- **SE:** `SRC:2;TGT:2;EFFECT:1`
- **Benchmark query membership:** CBQ-07
### ASP-MKI-126 — ASP.NET Core does not automatically set CultureInfo.CurrentCulture per request in the same way; localization middleware must be configured when equivalent behavior is required.
- **Concern:** ASP-MC-10
- **Evidence:** ASP-ESL-034 — The page explicitly documents this behavior and recommends UseRequestLocalization.
- **Interpretation:** Behavioral effect plus target realization.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00342
- **RA:** RA-P — Culture-selection rules are textual.
- **SE:** `SRC:2;TGT:2;EFFECT:1;STEP:1`
- **Benchmark query membership:** CBQ-07;CBQ-08
### ASP-MKI-127 — ASP.NET Core does not guarantee request thread affinity; code depending on affinity needs synchronization or an adapter-supported single-threaded request option.
- **Concern:** ASP-MC-10
- **Evidence:** ASP-ESL-034 — The technical-differences page explicitly states the lack of affinity and offers a SingleThreadedRequest option.
- **Interpretation:** Concurrency semantic effect.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00343
- **RA:** RA-P — Affected code patterns and synchronization policy are textual.
- **SE:** `SRC:2;TGT:2;EFFECT:1;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
### ASP-MKI-128 — GitHub Copilot app modernization is the current Microsoft-recommended tooling for migrating ASP.NET Framework MVC, Web API, and Web Forms applications to ASP.NET Core.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-010 — The current tooling page explicitly directs these workloads to the modernization extension.
- **Interpretation:** Current migration operator/tool.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00344
- **RA:** RA-F
- **SE:** `TGT:2;AUTO:2`
- **Benchmark query membership:** CBQ-04;ASP-EBQ-07
- **Modeling decision(s):** ASP-MD-016
### ASP-MKI-129 — The modernization agent analyzes a solution, identifies dependencies, generates an upgrade plan, and assists with automated code rewriting.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-010 — The tooling page explicitly lists analysis, dependency identification, planning, and code-rewrite assistance.
- **Interpretation:** Automation support characterization.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00344
- **RA:** RA-P — Exact transformation coverage is tool/version/project dependent.
- **SE:** `AUTO:2;STEP:1`
- **Benchmark query membership:** CBQ-04;CBQ-08;ASP-EBQ-07
### ASP-MKI-130 — .NET Upgrade Assistant is officially deprecated in favor of GitHub Copilot modernization.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-011 — The current Upgrade Assistant overview explicitly marks the tool deprecated.
- **Interpretation:** Tool support semantic effect.
- **Model status / construct(s):** MODELED / SemanticEffect
- **Model element ID(s):** _e00346
- **RA:** RA-F
- **SE:** `EFFECT:2;SRC:2;TGT:2`
- **Benchmark query membership:** CBQ-07;ASP-EBQ-07
- **Modeling decision(s):** ASP-MD-016
### ASP-MKI-131 — Upgrade Assistant remains historical evidence for automated analysis and common project upgrade transformations.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-011 — The page documents its analysis engine and project/configuration upgrade capabilities despite deprecation.
- **Interpretation:** Historical automation evidence.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00346
- **RA:** RA-P — Supported transformations depend on the historical tool version.
- **SE:** `AUTO:2;EFFECT:2`
- **Benchmark query membership:** CBQ-04;CBQ-07;ASP-EBQ-07
### ASP-MKI-132 — Porting tools can automate only part of a complex Framework-to-modern-.NET migration and manual work is still expected.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-012 — The porting overview explicitly notes complex projects remain complex and tools only help automate aspects of the journey.
- **Interpretation:** Automation limitation.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00352
- **RA:** RA-P — Residual manual effort is not quantitatively specified.
- **SE:** `AUTO:2;EFFECT:1`
- **Benchmark query membership:** CBQ-04;CBQ-07;ASP-EBQ-07
### ASP-MKI-133 — Porting guidance recommends examining dependencies before code migration and ensuring dependencies target modern .NET, .NET Standard, or .NET Core.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-012 — The porting overview explicitly recommends dependency examination first.
- **Interpretation:** Pre-migration requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00185
- **RA:** RA-P — Compatibility matrix is external.
- **SE:** `PRE:1`
- **Benchmark query membership:** CBQ-03
### ASP-MKI-134 — try-convert can help convert projects to SDK format but is not recommended for complicated custom build processes.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-012 — The porting overview explicitly states this limitation.
- **Interpretation:** Conditional automation support.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation
- **Model element ID(s):** _c00213
- **RA:** RA-P — What counts as complicated build process is contextual.
- **SE:** `AUTO:2;COND:1`
- **Benchmark query membership:** CBQ-02;CBQ-04;ASP-EBQ-07
### ASP-MKI-135 — Platform compatibility analysis can help identify APIs that are unsupported on modern .NET.
- **Concern:** ASP-MC-11
- **Evidence:** ASP-ESL-012 — The porting overview describes the platform compatibility analyzer for unsupported API checks.
- **Interpretation:** Automation/analysis support.
- **Model status / construct(s):** MODELED / Transformation
- **Model element ID(s):** _c00350
- **RA:** RA-F
- **SE:** `AUTO:2`
- **Benchmark query membership:** CBQ-04;ASP-EBQ-07
### ASP-MKI-136 — Each updated package should be tested before proceeding to further dependency updates.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-006 — The package-update procedure explicitly requires testing after every update.
- **Interpretation:** Incremental validation strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / Transformation;mappings
- **Model element ID(s):** _c00226;_map00186
- **RA:** RA-P — Acceptance oracle is textual.
- **SE:** `STEP:1;EFFECT:1`
- **Benchmark query membership:** CBQ-07;CBQ-08
### ASP-MKI-137 — Each supporting library should be tested independently before migrating its dependents.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-008 — The dependency-order rationale explicitly includes independent testing.
- **Interpretation:** Incremental validation strategy.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00176;_map00186
- **RA:** RA-P — Specific test set is external.
- **SE:** `STEP:1;EFFECT:1`
- **Benchmark query membership:** CBQ-07;CBQ-08;ASP-EBQ-06
### ASP-MKI-138 — Each migrated component should be tested in both Framework/Core coexistence environments during the incremental migration.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-009 — The guide explicitly says to ensure each migrated component works correctly in both environments.
- **Interpretation:** Validation requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / Preservation
- **Model element ID(s):** _pr00353
- **RA:** RA-P — Equivalence criteria are textual.
- **SE:** `STEP:1;PRES:1`
- **Benchmark query membership:** CBQ-06;CBQ-08
### ASP-MKI-139 — Authentication and session migration choices should be validated against sharing requirements, performance, and coexistence constraints.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-014;ASP-ESL-038 — Both official decision guides make the migration approach depend on coexistence/sharing/performance considerations.
- **Interpretation:** Decision-validation requirement.
- **Model status / construct(s):** PARTIALLY_MODELED / SemanticEffect
- **Model element ID(s):** _e00354
- **RA:** RA-P — Multi-criteria decision logic is not first-class.
- **SE:** `COND:1;EFFECT:1`
- **Benchmark query membership:** CBQ-02;CBQ-07
### ASP-MKI-140 — Temporary compatibility mechanisms should be removed once their migration purpose has ended, where the official guide identifies them as transitional.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-021;ASP-ESL-035 — Static-principal adapters are described as temporary and OWIN integration is explicitly recommended only as a migration state.
- **Interpretation:** Cleanup obligation.
- **Model status / construct(s):** PARTIALLY_MODELED / mappings
- **Model element ID(s):** _map00186
- **RA:** RA-P — A single model-wide phase boundary for cleanup is not first-class.
- **SE:** `CLEAN:2;BRIDGE:2`
- **Benchmark query membership:** CBQ-05
- **Modeling decision(s):** ASP-MD-017
### ASP-MKI-141 — The preferred final architecture is native ASP.NET Core rather than long-term dependence on Framework compatibility layers.
- **Concern:** ASP-MC-12
- **Evidence:** ASP-ESL-024;ASP-ESL-035 — Native Core is described as best for long-term performance/maintainability; OWIN/adapter states are migration aids.
- **Interpretation:** End-state design objective.
- **Model status / construct(s):** PARTIALLY_MODELED / Preservation
- **Model element ID(s):** _pr00355
- **RA:** RA-P — The concept of migration phase/end-state preference is textual.
- **SE:** `TGT:2;PRES:1;CLEAN:2`
- **Benchmark query membership:** CBQ-06
- **Modeling decision(s):** ASP-MD-017
