# Vue 2 → Vue 3 Evidence Record

**Case ID:** VUE23  
**Protocol version:** Report 11 comparative framework (frozen CBQC)  
**Corpus freeze / retrieval date:** 2026-09-24  
**Primary evidence:** Official Vue 3 Migration Guide corpus.  
**Corroboration:** Official Vue 2 and Vue 3 documentation.  
**Automation evidence:** official `vuejs/vue-codemod` repository.  
**Supplementary only:** the Medium and DEV practitioner reports.

## Method
The record follows the finalized protocol: freeze corpus → extract ESLs/MKIs → identify Migration Concerns → derive the eight CBQ Reference Answer Sets + define EBQs → construct SMDSL model + record MDs/Activity → RA/SE/KC/AQ coding. MKIs were extracted before assigning SMDSL constructs. Practitioner sources are supplementary and do not override the official reference corpus.
Our strict modeling rule: an MKI was not forced into a semantically weak SMDSL construct. Where SMDSL can identify a concern but essential semantics remain textual, the item is coded as partial rather than fully represented.

## 1. Source Register

Note: the Breaking Changes index, Migration Build workflow and feature reference, and framework-level recommendations were inspected as the official migration corpus. Source and target documentation were used to corroborate platform semantics. In the Migration Build evidence, the migration-build table contains `COMPILER_V_FOR_REF` only as a short feature-reference label (`ref in v-for (compiler support)`) without enough migration semantics on that page to form a precise independent MKI; it is therefore recorded as a corpus observation rather than converted into an assertion that would require inference.

| ESL | Role | Document / section |
|---|---|---|
| VUE-ESL-001 | Official migration reference | [Vue 3 Migration Guide](https://v3-migration.vuejs.org/) — Overview / Notable New Features / navigation |
| VUE-ESL-002 | Official migration reference | [Migration Build](https://v3-migration.vuejs.org/migration-build.html) — Overview / Intended Use Cases / Known Limitations / Expectations |
| VUE-ESL-003 | Official migration reference | [Migration Build](https://v3-migration.vuejs.org/migration-build.html) — Upgrade Workflow / Preparations / Installation / warnings / completion |
| VUE-ESL-004 | Official migration reference | [Migration Build](https://v3-migration.vuejs.org/migration-build.html) — Compatibility Configuration / Compiler-specific Config / Feature Reference |
| VUE-ESL-005 | Official migration reference | [Breaking Changes](https://v3-migration.vuejs.org/breaking-changes/) — Breaking Changes index |
| VUE-ESL-006 | Official migration reference | [Global API Application Instance](https://v3-migration.vuejs.org/breaking-changes/global-api) — Application instance / config / global registrations / prototype / extend / plugins |
| VUE-ESL-007 | Official migration reference | [Global API Treeshaking](https://v3-migration.vuejs.org/breaking-changes/global-api-treeshaking) — Named exports / tree-shaking |
| VUE-ESL-008 | Official migration reference | [v-model](https://v3-migration.vuejs.org/breaking-changes/v-model) — Overview / Migration Strategy |
| VUE-ESL-009 | Official migration reference | [key Attribute](https://v3-migration.vuejs.org/breaking-changes/key-attribute) — Overview / Migration Strategy |
| VUE-ESL-010 | Official migration reference | [v-if vs. v-for Precedence](https://v3-migration.vuejs.org/breaking-changes/v-if-v-for) — Overview / Migration Strategy |
| VUE-ESL-011 | Official migration reference | [v-bind Merge Behavior](https://v3-migration.vuejs.org/breaking-changes/v-bind) — Overview / Migration Strategy |
| VUE-ESL-012 | Official migration reference | [.native Modifier Removed](https://v3-migration.vuejs.org/breaking-changes/v-on-native-modifier-removed) — Overview / Migration Strategy |
| VUE-ESL-013 | Official migration reference | [Functional Components](https://v3-migration.vuejs.org/breaking-changes/functional-components) — Overview / Migration Strategy |
| VUE-ESL-014 | Official migration reference | [Async Components](https://v3-migration.vuejs.org/breaking-changes/async-components) — Overview / 3.x Syntax |
| VUE-ESL-015 | Official migration reference | [emits Option](https://v3-migration.vuejs.org/breaking-changes/emits-option) — Migration Strategy / native event interaction |
| VUE-ESL-016 | Official migration reference | [Render Function API](https://v3-migration.vuejs.org/breaking-changes/render-function-api) — Overview / Migration Strategy / library authors |
| VUE-ESL-017 | Official migration reference | [Slots Unification](https://v3-migration.vuejs.org/breaking-changes/slots-unification.html) — Overview / Migration Strategy |
| VUE-ESL-018 | Official migration reference | [$listeners Removed](https://v3-migration.vuejs.org/breaking-changes/listeners-removed) — Overview / Migration Strategy |
| VUE-ESL-019 | Official migration reference | [$attrs includes class & style](https://v3-migration.vuejs.org/breaking-changes/attrs-includes-class-style) — Overview / Migration Strategy |
| VUE-ESL-020 | Official migration reference | [Custom Elements Interop](https://v3-migration.vuejs.org/breaking-changes/custom-elements-interop) — Compiler config / is semantics / vue: prefix / Migration Strategy |
| VUE-ESL-021 | Official migration reference | [KeyCode Modifiers](https://v3-migration.vuejs.org/breaking-changes/keycode-modifiers) — Overview / Migration Strategy |
| VUE-ESL-022 | Official migration reference | [Events API](https://v3-migration.vuejs.org/breaking-changes/events-api) — Overview / Migration Strategy |
| VUE-ESL-023 | Official migration reference | [Filters](https://v3-migration.vuejs.org/breaking-changes/filters) — Overview / Migration Strategy |
| VUE-ESL-024 | Official migration reference | [Inline Template Attribute](https://v3-migration.vuejs.org/breaking-changes/inline-template-attribute) — Overview / Migration Strategy |
| VUE-ESL-025 | Official migration reference | [$children](https://v3-migration.vuejs.org/breaking-changes/children) — Overview / Migration Strategy |
| VUE-ESL-026 | Official migration reference | [propsData](https://v3-migration.vuejs.org/breaking-changes/props-data) — Overview / Migration Strategy |
| VUE-ESL-027 | Official migration reference | [Custom Directives](https://v3-migration.vuejs.org/breaking-changes/custom-directives) — Overview / Migration Strategy |
| VUE-ESL-028 | Official migration reference | [Data Option](https://v3-migration.vuejs.org/breaking-changes/data-option) — Overview / Migration Strategy |
| VUE-ESL-029 | Official migration reference | [Attribute Coercion Behavior](https://v3-migration.vuejs.org/breaking-changes/attribute-coercion) — Overview / Migration Strategy |
| VUE-ESL-030 | Official migration reference | [Transition Classes](https://v3-migration.vuejs.org/breaking-changes/transition) — Overview / Migration Strategy |
| VUE-ESL-031 | Official migration reference | [Transition as Root](https://v3-migration.vuejs.org/breaking-changes/transition-as-root) — Overview / Migration Strategy |
| VUE-ESL-032 | Official migration reference | [Transition Group Root](https://v3-migration.vuejs.org/breaking-changes/transition-group) — Overview / Migration Strategy |
| VUE-ESL-033 | Official migration reference | [Watch on Arrays](https://v3-migration.vuejs.org/breaking-changes/watch) — Overview / Migration Strategy |
| VUE-ESL-034 | Official migration reference | [Props Default Function this Access](https://v3-migration.vuejs.org/breaking-changes/props-default-this) — Overview / Migration Strategy |
| VUE-ESL-035 | Official migration reference | [Mount API Changes](https://v3-migration.vuejs.org/breaking-changes/mount-changes) — Overview / Migration Strategy |
| VUE-ESL-036 | Official migration reference | [VNode Lifecycle Events](https://v3-migration.vuejs.org/breaking-changes/vnode-lifecycle-events) — Overview / Migration Strategy |
| VUE-ESL-037 | Official migration reference | [New Framework-level Recommendations](https://v3-migration.vuejs.org/recommendations) — Build tool / Router / State / IDE / TS / SSG / JSX |
| VUE-ESL-038 | Official source-platform documentation | [Vue 2 Guide](https://v2.vuejs.org/v2/guide/) — Guide index / source semantics |
| VUE-ESL-039 | Official source-platform documentation | [Vue 2 API](https://v2.vuejs.org/v2/api/) — data / filters / children / global API and instance semantics |
| VUE-ESL-040 | Official source-platform documentation | [Vue 2 Render Functions & JSX](https://v2.vuejs.org/v2/guide/render-function) — Render function source semantics |
| VUE-ESL-041 | Official source-platform documentation | [Vue 2 Custom Directives](https://v2.vuejs.org/v2/guide/custom-directive) — Directive hook source semantics |
| VUE-ESL-042 | Official target-platform documentation | [Vue 3 Guide](https://vuejs.org/guide/introduction.html) — Introduction / Options API and Composition API |
| VUE-ESL-043 | Official target-platform documentation | [Vue 3 Application API](https://vuejs.org/api/application.html) — createApp / app-scoped APIs |
| VUE-ESL-044 | Official target-platform documentation | [Vue 3 Reactivity in Depth](https://vuejs.org/guide/extras/reactivity-in-depth.html) — Proxy-based reactivity / Options built on Composition |
| VUE-ESL-045 | Official automation/tooling | [vuejs/vue-codemod](https://github.com/vuejs/vue-codemod) — README / migration path / codemods / cautions |
| VUE-ESL-046 | Practitioner supplementary | [Vue 2 to Vue 3 — a nearly painless approach](https://kilian-h.medium.com/vue-2-to-vue-3-a-nearly-painless-approach-d46c13cca63a) — Practitioner experience |
| VUE-ESL-047 | Practitioner supplementary | [From Vue 2 to 3: a long journey](https://dev.to/nikhilverma/from-vue-2-to-3-a-long-journey-58ff) — Practitioner experience |

## 2. MKI Record

### VUE-MKI-001 — @vue/compat is a Vue 3 build that provides configurable Vue 2-compatible behavior.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** Temporary compatibility mechanism.
- **Facets:** SRC,TGT,REL,BRIDGE
- **SMDSL model element(s):** _map0001;_c0001;_c0002;_c0004
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;BRIDGE:2

### VUE-MKI-002 — The migration build runs in Vue 2 compatibility mode by default and changed/deprecated Vue 3 behavior emits runtime warnings.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** Compatibility defaults and diagnostic behavior.
- **Facets:** BRIDGE,EFFECT
- **SMDSL model element(s):** _map0001;_c0001;_c0003;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** BRIDGE:2;EFFECT:1

### VUE-MKI-003 — Compatibility behavior can be enabled or disabled per component through compatConfig.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002;VUE-ESL-004
- **Interpretation:** Staged compatibility can be scoped per component.
- **Facets:** COND,BRIDGE
- **SMDSL model element(s):** _map0001;_c0001;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;BRIDGE:2

### VUE-MKI-004 — Dependencies that rely on Vue 2 internal APIs or undocumented behavior can make an application unsuitable for the migration build until those dependencies are upgraded or replaced.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** Eligibility constraint.
- **Facets:** COND,PRE,EFFECT
- **SMDSL model element(s):** _map0001;_c0001
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;PRE:1;EFFECT:1

### VUE-MKI-005 — Projects that must support Internet Explorer 11 or below must remain on Vue 2 because Vue 3 does not support IE11.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** Hard migration eligibility constraint.
- **Facets:** COND,PRE,EFFECT
- **SMDSL model element(s):** _map0001;_c0004;_c0001;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;PRE:1;EFFECT:1

### VUE-MKI-006 — Custom SSR migration is more involved: vue-server-renderer is replaced by @vue/server-renderer; Vue 3 has no bundle renderer; Vite is recommended for Vue 3 SSR.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** SSR-specific migration path.
- **Facets:** SRC,TGT,REL,COND,STEP
- **SMDSL model element(s):** _map0001;_c0004;_c0001;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1;STEP:1

### VUE-MKI-007 — Before migration, deprecated named/scoped slot syntax should be updated to the newer v-slot syntax that is already supported in Vue 2.6.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003
- **Interpretation:** Preparation.
- **Facets:** PRE,STEP
- **SMDSL model element(s):** _map0001;_pmr0001
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** PRE:1;STEP:1

### VUE-MKI-008 — Migration-build installation requires Vue 3 and @vue/compat at matching versions, and vue-template-compiler is replaced by @vue/compiler-sfc.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003
- **Interpretation:** Dependency/tooling baseline.
- **Facets:** PRE,SRC,TGT,REL,STEP
- **SMDSL model element(s):** _map0001;_c0004;_c0001;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** PRE:1;SRC:2;TGT:2;REL:2;STEP:1

### VUE-MKI-009 — Using the migration build requires aliasing vue to @vue/compat and configuring compatibility mode; compiler-specific compatibility flags belong in build compilerOptions when templates are precompiled.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003;VUE-ESL-004
- **Interpretation:** Compatibility setup differs by compilation mode.
- **Facets:** BRIDGE,COND,STEP
- **SMDSL model element(s):** _map0001;_c0001;_c0002;_c0003
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** BRIDGE:2;COND:1;STEP:1

### VUE-MKI-010 — Warnings originating from application source should be fixed incrementally; individual components can opt into Vue 3 behavior while the rest remains in compatibility mode.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003
- **Interpretation:** Ordered staged migration procedure.
- **Facets:** STEP,BRIDGE,COND
- **SMDSL model element(s):** _map0001;_c0001;_c0002
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** STEP:1;BRIDGE:2;COND:1

### VUE-MKI-012 — The application entry must be updated to the new global mounting API.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003;VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,STEP
- **SMDSL model element(s):** _map0001;_c0007
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;STEP:1

### VUE-MKI-013 — With Vue Router 4, using <transition> or <keep-alive> around <router-view> requires the new scoped-slot based router-view syntax.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003;VUE-ESL-037
- **Interpretation:** Router-view-specific migration consequence after router upgrade.
- **Facets:** SRC,TGT,REL,COND,STEP
- **SMDSL model element(s):** _map0001;_c0005
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1;STEP:1

### VUE-MKI-014 — After migration warnings are resolved, @vue/compat should be removed and the application should switch to the standard Vue 3 build unless dependencies still require Vue 2 behavior.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-003
- **Interpretation:** Explicit bridge cleanup.
- **Facets:** BRIDGE,CLEANUP,COND,STEP
- **SMDSL model element(s):** _map0001;_c0001;_c0002;_c0004
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** BRIDGE:2;CLEANUP:2;COND:1;STEP:1

### VUE-MKI-015 — The migration build may be shipped temporarily to production with a small performance/size overhead.
- **Concern:** VUE-MC-01 — Migration baseline, eligibility, and compatibility build
- **Evidence source location(s):** VUE-ESL-002
- **Interpretation:** Temporary deployment is allowed but has overhead.
- **Facets:** BRIDGE,EFFECT,COND
- **SMDSL model element(s):** _map0001;_c0003
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** BRIDGE:2;EFFECT:1;COND:1

### VUE-MKI-016 — The mutable global Vue configuration/registration model is replaced by an application instance returned by createApp().
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006;VUE-ESL-043
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0007;_c0012;_c0011
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-017 — Vue.config becomes the application-scoped app.config API in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0008;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-018 — Vue.component becomes the application-scoped app.component API in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0009;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-019 — Vue.directive becomes the application-scoped app.directive API in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0010;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-020 — Vue.mixin becomes the application-scoped app.mixin API in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0011;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-021 — Vue.use becomes the application-scoped app.use API in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0012;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-022 — Vue.prototype is replaced by app.config.globalProperties for global instance properties; application-level provide/inject may be a better target for shared dependencies.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Intent-dependent alternative target.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0002;_c0013;_c0007
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-023 — Vue.extend is removed from the primary Vue 3 API; plain component options can be used, defineComponent supports type inference, and extends remains available for inheritance.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** One source idiom has several target realizations.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0002;_c0014;_c0073;_c0016
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-024 — UMD plugins should no longer rely on automatic global Vue.use installation and should be installed explicitly on an application instance.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,STEP
- **SMDSL model element(s):** _map0002;_c0012
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;STEP:1

### VUE-MKI-025 — Vue.config.productionTip is removed.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;EFFECT:1

### VUE-MKI-026 — Vue.config.ignoredElements is replaced by compilerOptions.isCustomElement for custom-element recognition.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-006;VUE-ESL-020
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0015
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-027 — Global APIs that do not mutate global behavior, such as nextTick, version, compile and the reactivity replacement for observable, are exposed as named imports to support tree-shaking.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-007
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0072
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-028 — Vue.observable is replaced by reactive().
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-007
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0002;_c0016
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-029 — Vue.set/Vue.delete and instance $set/$delete are removed because Vue 3's Proxy-based reactivity no longer needs these helpers.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-005;VUE-ESL-044
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0017;_c0073;_c0016
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-030 — Component v-model default prop changes from value to modelValue.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0003;_c0018;_c0019
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-031 — Component v-model default event changes from input to update:modelValue.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0003;_c0019;_c0018
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-032 — The component model option is removed and its customization role is replaced by v-model arguments.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0003;_c0020;_c0021
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-033 — The .sync modifier is removed and replaced by argument-based v-model.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0003;_c0021;_c0020
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-034 — Vue 3 supports multiple v-model bindings on one component.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Target capability newly available; no mandatory source migration relation.
- **Facets:** TGT,REL
- **SMDSL model element(s):** _map0003;_c0021
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** TGT:2;REL:0

### VUE-MKI-035 — Vue 3 supports custom v-model modifiers.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-008
- **Interpretation:** Target capability newly available; optional modernization rather than migration requirement.
- **Facets:** TGT,REL
- **SMDSL model element(s):** _map0003;_c0020
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** TGT:2;REL:0

### VUE-MKI-036 — Keys on v-if/v-else branches are no longer required; if supplied manually, sibling branch keys must be unique.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-009
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0003;_c0074
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-037 — For <template v-for>, key should be placed on the <template> element rather than on child elements.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-009
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0003;_c0022;_c0075;_c0023
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-038 — When v-if and v-for appear on the same element, Vue 3 gives v-if higher precedence; the guide recommends avoiding the combination, e.g. by filtering in a computed property.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-010
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0003;_c0023;_c0024
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-039 — The merge behavior of v-bind="object" becomes order-sensitive, so later bindings can override earlier ones according to declaration order.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-011
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0003;_c0025
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-040 — The .native event modifier is removed; listeners for events not declared in emits may fall through to a component's root element.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-012;VUE-ESL-015
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0003;_c0027;_c0026
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-041 — Component events should be declared with emits; otherwise re-emitting a native event can cause duplicate invocation when the listener also falls through to the root element.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-015
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** PRE,TGT,EFFECT,STEP
- **SMDSL model element(s):** _map0003;_c0027
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** PRE:1;TGT:2;EFFECT:1;STEP:1

### VUE-MKI-042 — Numeric keyCode modifiers and config.keyCodes aliases are removed; named KeyboardEvent.key modifiers should be used, with direct event.key checks for characters not expressible as modifiers.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-021
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND,AUTO
- **SMDSL model element(s):** _map0003;_c0028;_c0029
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1;AUTO:2

### VUE-MKI-043 — A plain <template> with no Vue structural directive is treated as a native template element in Vue 3 rather than automatically rendering only its inner content.
- **Concern:** VUE-MC-03 — Template directives and binding semantics
- **Evidence source location(s):** VUE-ESL-005;VUE-ESL-004
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0003;_c0075;_c0023
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-044 — The functional:true component option and functional SFC template attribute are removed; functional components are plain functions in Vue 3.
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-013
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0004;_c0031;_c0030;_c0033
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-045 — Because stateful component performance is now comparable and fragments support multiple roots, the guide recommends ordinary stateful components when special functional semantics are unnecessary.
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-013
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** COND,TGT,EFFECT
- **SMDSL model element(s):** _map0004;_c0030
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;TGT:2;EFFECT:1

### VUE-MKI-046 — Async components must be explicitly wrapped with defineAsyncComponent().
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-014
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0004;_c0032;_c0033
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-047 — The advanced async-component component option is renamed to loader.
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-014
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0004;_c0033
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-048 — Async component loader functions no longer receive resolve/reject arguments directly and must return a Promise.
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-014
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0004;_c0034;_c0033
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-049 — defineAsyncComponent should not be used for Vue Router lazy-loaded route components; the router has its own lazy-loading mechanism.
- **Concern:** VUE-MC-04 — Components and component events
- **Evidence source location(s):** VUE-ESL-014
- **Interpretation:** Applicability boundary.
- **Facets:** COND
- **SMDSL model element(s):** _map0004;_c0032
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1

### VUE-MKI-050 — Render functions no longer receive h as an argument; h is imported from Vue.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-016
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0005;_c0035
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-051 — Vue 3 VNodes are context-free and string component names in render functions must be resolved explicitly with resolveComponent.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-016
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0005;_c0036
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-052 — VNode data/props passed to h use a flatter property structure in Vue 3.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-016
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0005;_c0037
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-053 — Library authors using render functions must externalize Vue correctly because h is imported from vue.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-016
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** COND,PRE,EFFECT
- **SMDSL model element(s):** _map0005;_c0035
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;PRE:1;EFFECT:1

### VUE-MKI-054 — Normal and scoped slots are unified; this.$scopedSlots is removed and slots are exposed through this.$slots as functions.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-017
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0005;_c0038
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-055 — Programmatic slot access changes from a slot value to calling the slot as a function.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-017
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0005;_c0039
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-056 — $listeners is removed and event listeners are included in $attrs using onX-style keys.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-018
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0005;_c0040
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-057 — $attrs now includes class and style; with inheritAttrs:false, existing components may apply class/style to a different element and must be visually validated.
- **Concern:** VUE-MC-05 — Render functions, slots, listeners, and attributes
- **Evidence source location(s):** VUE-ESL-019
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT,STEP
- **SMDSL model element(s):** _map0005;_c0041
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1;STEP:1

### VUE-MKI-058 — Custom-element recognition moves from runtime Vue.config.ignoredElements to template-compiler isCustomElement configuration.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-020
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0006;_c0042
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-059 — When templates are precompiled, isCustomElement must be configured in build/compiler options; runtime app.config.compilerOptions affects only runtime compilation.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-020
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** COND,PRE,EFFECT
- **SMDSL model element(s):** _map0006;_c0042
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;PRE:1;EFFECT:1

### VUE-MKI-060 — Special Vue handling of the is attribute is restricted to <component>; on ordinary elements/components it follows native/ordinary attribute semantics.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-020
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0006;_c0043
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-061 — For in-DOM templates that used is on native elements to work around HTML parsing restrictions, Vue 3 requires the vue: prefix to resolve the value as a Vue component.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-020
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0006;_c0043
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-062 — Custom directive hooks are renamed to align with component lifecycle hooks.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-027;VUE-ESL-041
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0006;_c0044;_c0077
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-063 — Custom directive binding.expression is removed.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-027
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,REL,EFFECT
- **SMDSL model element(s):** _map0006;_c0077;_c0045
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;EFFECT:1

### VUE-MKI-064 — In custom directives, access to the component instance moves to binding.instance.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-027
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0006;_c0077;_c0045
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-065 — Applying a custom directive to a multi-root component is ambiguous and may not behave as in a single-root component.
- **Concern:** VUE-MC-06 — Custom elements and directives
- **Evidence source location(s):** VUE-ESL-027
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** COND,EFFECT
- **SMDSL model element(s):** _map0006;_c0077
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;EFFECT:1

### VUE-MKI-066 — Component data must always be declared as a function; a plain data object is no longer accepted.
- **Concern:** VUE-MC-07 — Reactivity, data, props, and watchers
- **Evidence source location(s):** VUE-ESL-028;VUE-ESL-039
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0007;_c0046;_c0047
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-067 — Data contributed by mixins/extends is merged shallowly in Vue 3 rather than recursively/deeply.
- **Concern:** VUE-MC-07 — Reactivity, data, props, and watchers
- **Evidence source location(s):** VUE-ESL-028
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0007;_c0047;_c0049
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-068 — A prop default factory no longer has component-instance this access; it receives raw props and can use inject for injected values.
- **Concern:** VUE-MC-07 — Reactivity, data, props, and watchers
- **Evidence source location(s):** VUE-ESL-034
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0007;_c0048;_c0050
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-069 — Watching an array triggers by default only when the array reference is replaced; mutation observation requires deep watching.
- **Concern:** VUE-MC-07 — Reactivity, data, props, and watchers
- **Evidence source location(s):** VUE-ESL-033
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT,COND
- **SMDSL model element(s):** _map0007;_c0049;_c0050
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1;COND:1

### VUE-MKI-070 — For Vue 3.5+, deep:1 can watch array replacement and mutation without traversing deeply into array elements; Vue 3.0–3.4 require deep:true.
- **Concern:** VUE-MC-07 — Reactivity, data, props, and watchers
- **Evidence source location(s):** VUE-ESL-033
- **Interpretation:** Target-version-sensitive guidance.
- **Facets:** COND,TGT,EFFECT
- **SMDSL model element(s):** _map0007;_c0049;_c0050
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** COND:1;TGT:2;EFFECT:1

### VUE-MKI-072 — $on, $off and $once are removed from component instances; $emit remains for declaratively attached parent listeners.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-022
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0008;_c0052
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-073 — There is no migration path for listening to a component's own emitted events through the removed instance emitter API.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-022
- **Interpretation:** No direct target equivalent.
- **Facets:** SRC,REL
- **SMDSL model element(s):** _map0008;_c0052;_c0058
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;REL:2

### VUE-MKI-074 — The event-bus pattern based on a Vue instance can be replaced by an external event-emitter library such as mitt or tiny-emitter.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-022
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0008;_c0051
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-075 — Filters are removed; local formatting should be replaced by methods or computed properties.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-023
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0008;_c0053;_c0054
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-076 — Global-filter-like behavior can be approximated through app.config.globalProperties, but this provides methods rather than filter syntax/computed semantics.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-023
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND,EFFECT
- **SMDSL model element(s):** _map0008;_c0053;_c0054
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1;EFFECT:1

### VUE-MKI-077 — The inline-template attribute is removed; affected templates require restructuring using supported component/template mechanisms.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-024
- **Interpretation:** Intent-dependent restructuring.
- **Facets:** SRC,REL,STEP
- **SMDSL model element(s):** _map0008;_c0055
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;STEP:1

### VUE-MKI-078 — $children is removed; template refs or explicit parent-child communication can replace direct child-instance access depending on intent.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-025;VUE-ESL-039
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0008;_c0056
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-079 — The propsData option is removed; root props are passed as the second argument to createApp.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-026
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0008;_c0057
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-080 — The $destroy instance method is removed; users should no longer manually manage the lifecycle of individual Vue components.
- **Concern:** VUE-MC-08 — Removed instance/template APIs
- **Evidence source location(s):** VUE-ESL-005;VUE-ESL-004
- **Interpretation:** No direct lifecycle API replacement.
- **Facets:** SRC,REL,EFFECT
- **SMDSL model element(s):** _map0008;_c0058
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;EFFECT:1

### VUE-MKI-081 — The default transition CSS classes v-enter and v-leave are renamed to v-enter-from and v-leave-from (and equivalent named-transition prefixes).
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-030;VUE-ESL-003
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0009;_c0059;_c0061
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-082 — Transition classes are the migration-build feature called out as lacking runtime warnings, so project-wide static search is required.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-003;VUE-ESL-030
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** AUTO,STEP,EFFECT
- **SMDSL model element(s):** _map0009;_c0059
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** AUTO:2;STEP:1;EFFECT:1

### VUE-MKI-083 — Using <transition> as the root of a reusable component no longer supports the old external-toggle behavior; the conditional should be moved inside the transition structure.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-031
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0009;_c0060
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-084 — <TransitionGroup> no longer renders a span wrapper by default; use an explicit tag when a wrapper is required.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-032
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0009;_c0061
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-085 — Mounting a Vue 3 application preserves the mount container and replaces its innerHTML instead of replacing the mount element itself.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-035;VUE-ESL-004
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0009;_c0062
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-086 — VNode lifecycle event listeners move from the Vue 2 hook:* convention to the Vue 3 lifecycle-listener convention documented for vnode hooks.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-036;VUE-ESL-005
- **Interpretation:** Documentation-version-sensitive naming needs source-specific care.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0009;_c0083;_c0063
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-087 — beforeDestroy/destroyed lifecycle hooks are renamed to beforeUnmount/unmounted.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-005
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,AUTO
- **SMDSL model element(s):** _map0009;_c0064
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2;AUTO:2

### VUE-MKI-088 — Vue Router must use the Vue 3-compatible v4 line and has its own breaking-change migration guide.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037;VUE-ESL-003
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,PRE
- **SMDSL model element(s):** _map0010;_c0005
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;PRE:1

### VUE-MKI-089 — Vue CLI supports Vue 3 but is in maintenance; Vite is the recommended build toolchain for Vue 3 projects.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** Recommendation, not a mandatory Vue-core migration.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0010;_c0065;_c0067;_c0068
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-090 — Vuex 4 supports Vue 3 with largely the Vuex 3 API and can be used for existing stores; Pinia is the recommended modern large-scale state-management solution.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** Alternative/optional ecosystem path.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0010;_c0084;_c0065;_c0067
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-091 — Vetur should be replaced by the Vue 3-era official VS Code support (Volar in the migration guide) and Vetur disabled to avoid conflict.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,PRE
- **SMDSL model element(s):** _map0010;_c0066
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;PRE:1

### VUE-MKI-092 — vue-tsc provides command-line type checking and declaration generation for Vue SFCs.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** New optional tooling capability, not a mandatory source migration.
- **Facets:** TGT,REL
- **SMDSL model element(s):** _map0010;_f0171
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** TGT:2;REL:0

### VUE-MKI-093 — VuePress users may consider VitePress as the Vue 3/Vite-oriented successor, but this is a framework-level recommendation rather than a required Vue application migration step.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL,COND
- **SMDSL model element(s):** _map0010;_c0067;_c0065;_c0068
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;COND:1

### VUE-MKI-094 — Vue 3 JSX support uses @vue/babel-plugin-jsx instead of @vue/babel-preset-jsx.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-037
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,REL
- **SMDSL model element(s):** _map0010;_c0068
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** SRC:2;TGT:2;REL:2

### VUE-MKI-095 — Official vue-codemod/ESLint tooling can automate or assist selected migration edits, but generated changes must still be reviewed because subtle runtime differences can remain.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-045
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** AUTO,EFFECT,PRE
- **SMDSL model element(s):** _map0010;_c0065
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** AUTO:2;EFFECT:1;PRE:1

### VUE-MKI-096 — Documented automated transformations include selected global-API/createApp/render-function/Vuex/Router rewrites and lint-fixable changes such as .sync/keyCode/data declaration; other changes remain manual or warning-driven.
- **Concern:** VUE-MC-10 — Framework ecosystem and tooling
- **Evidence source location(s):** VUE-ESL-045
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** AUTO,STEP
- **SMDSL model element(s):** _map0010
- **Model status:** MODEL_REGION_ONLY
- **RA:** RA-P
- **SE:** AUTO:2;STEP:1

### VUE-MKI-097 — Boolean false bound to a non-boolean attribute is serialized as the string "false" rather than removing the attribute; null/undefined should be used to remove it.
- **Concern:** VUE-MC-11 — Behavioral and semantic compatibility
- **Evidence source location(s):** VUE-ESL-029
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0011;_c0070;_c0071
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-098 — Vue 3 drops the special enumerated-attribute coercion category and treats those attributes like ordinary non-boolean attributes.
- **Concern:** VUE-MC-11 — Behavioral and semantic compatibility
- **Evidence source location(s):** VUE-ESL-029
- **Interpretation:** Direct migration assertion; no additional interpretation recorded.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0011;_c0071;_c0070
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-099 — Changes to $attrs, emits/native listener fallthrough, v-bind order, v-if/v-for precedence, data merge, array watching, mounting, and transition structure can preserve syntactic validity while changing behavior.
- **Concern:** VUE-MC-11 — Behavioral and semantic compatibility
- **Evidence source location(s):** VUE-ESL-010;VUE-ESL-011;VUE-ESL-015;VUE-ESL-019;VUE-ESL-028;VUE-ESL-033;VUE-ESL-035
- **Interpretation:** Cross-cutting semantic validation concern.
- **Facets:** EFFECT
- **SMDSL model element(s):** _map0011
- **Model status:** MODEL_REGION_ONLY
- **RA:** RA-P
- **SE:** EFFECT:1

### VUE-MKI-100 — Vue 3 continues to support the Options API; adopting the Composition API is not a mandatory Vue 2→3 migration step.
- **Concern:** VUE-MC-12 — Preserved/optional target capabilities
- **Evidence source location(s):** VUE-ESL-042
- **Interpretation:** Important scope guard against over-modeling optional modernization.
- **Facets:** PRES,TGT
- **SMDSL model element(s):** _map0012;_c0078
- **Model status:** REPRESENTED
- **RA:** RA-F
- **SE:** PRES:2;TGT:2

### VUE-MKI-101 — Composition API, script setup, Teleport, Fragments and other notable Vue 3 features are target capabilities to consider, not mandatory one-to-one migration targets for existing Vue 2 code.
- **Concern:** VUE-MC-12 — Preserved/optional target capabilities
- **Evidence source location(s):** VUE-ESL-001;VUE-ESL-042
- **Interpretation:** New-target capabilities kept outside mandatory mapping.
- **Facets:** TGT,COND,REL
- **SMDSL model element(s):** _map0012;_c0078
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** TGT:2;COND:1;REL:0

### VUE-MKI-102 — Production devtools configuration is no longer a runtime Vue.config setting; the migration-build feature reference treats production devtools as a build-time flag.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-004
- **Interpretation:** Runtime-to-build-time configuration move.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0079
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

### VUE-MKI-103 — Vue.util is a private API and is no longer available in Vue 3.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-004
- **Interpretation:** Removed private global API; no documented direct replacement.
- **Facets:** SRC,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0080;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;EFFECT:1

### VUE-MKI-104 — Vue.config.silent is removed.
- **Concern:** VUE-MC-02 — Application instance and global APIs
- **Evidence source location(s):** VUE-ESL-004
- **Interpretation:** Removed configuration option.
- **Facets:** SRC,REL,EFFECT
- **SMDSL model element(s):** _map0002;_c0081;_c0073
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;REL:2;EFFECT:1

### VUE-MKI-105 — Vue 3 compiler whitespace handling defaults to "condense".
- **Concern:** VUE-MC-11 — Behavioral and semantic compatibility
- **Evidence source location(s):** VUE-ESL-004
- **Interpretation:** Default compiler whitespace behavior changes.
- **Facets:** SRC,TGT,EFFECT
- **SMDSL model element(s):** _map0011;_c0082
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;EFFECT:1

### VUE-MKI-106 — Component instances no longer emit hook:x lifecycle events.
- **Concern:** VUE-MC-09 — DOM, mounting, transitions, and lifecycle events
- **Evidence source location(s):** VUE-ESL-004;VUE-ESL-036
- **Interpretation:** Lifecycle-listener convention changes.
- **Facets:** SRC,TGT,REL,EFFECT
- **SMDSL model element(s):** _map0009;_c0083
- **Model status:** REPRESENTED
- **RA:** RA-P
- **SE:** SRC:2;TGT:2;REL:2;EFFECT:1

## 3. Migration Concern Record
| Concern | Definition | MKIs | SD | MR | Consolidated |
|---|---|---:|---:|---:|---|
| VUE-MC-01 — Migration baseline, eligibility, and compatibility build | Preparation, eligibility constraints, migration-build staging, warnings, and final removal. | 14 | 5 | 1 | Yes |
| VUE-MC-02 — Application instance and global APIs | Shift from mutable global Vue APIs/configuration to application-scoped APIs and named exports. | 17 | 7 | 1 | Yes |
| VUE-MC-03 — Template directives and binding semantics | v-model, key, v-if/v-for, v-bind merge order, .native, and key modifiers. | 14 | 9 | 1 | Yes |
| VUE-MC-04 — Components and component events | Functional/async components and the emits contract. | 6 | 2 | 1 | Yes |
| VUE-MC-05 — Render functions, slots, listeners, and attributes | Programmatic rendering and instance attribute/listener changes. | 8 | 4 | 1 | Yes |
| VUE-MC-06 — Custom elements and directives | Compiler-time custom-element handling, is semantics, and directive lifecycle changes. | 8 | 3 | 1 | Yes |
| VUE-MC-07 — Reactivity, data, props, and watchers | data option, mixin merging, props default context, set/delete, array watching. | 5 | 4 | 1 | Yes |
| VUE-MC-08 — Removed instance/template APIs | Events API, filters, inline-template, $children, propsData, manual destroy. | 9 | 8 | 1 | Yes |
| VUE-MC-09 — DOM, mounting, transitions, and lifecycle events | Mount container semantics, transition changes, template behavior, and vnode lifecycle listeners. | 8 | 8 | 1 | Yes |
| VUE-MC-10 — Framework ecosystem and tooling | Router, state management, build tool, IDE, TypeScript, SSG, JSX, and codemod support. | 9 | 3 | 1 | Yes |
| VUE-MC-11 — Behavioral and semantic compatibility | Cross-cutting semantic changes requiring validation beyond syntactic rewrites. | 4 | 9 | 1 | Yes |
| VUE-MC-12 — Preserved/optional target capabilities | Capabilities that remain valid or are optional new features rather than mandatory migration steps. | 2 | 2 | 1 | Yes |

## 4. Benchmark Query Record

Note: RAS is Reference Answer Set. QSB is Query Synthesis Burden which is defined as the number of distinct Evidence Source Locations that contribute at least one item to the query's Reference Answer Set.

| ID | Scope | Query | RAS size | QSB | AQ | Rationale |
|---|---|---|---:|---:|---|---|
| CBQ-01 | Core | Which source capabilities have no direct target equivalent? | 11 | 9 | AQ-D | NoDirectMapping is a typed complexity with source and approximation references. |
| CBQ-02 | Core | Which migration items are subject to applicability conditions? | 28 | 18 | AQ-D | ApplicabilityCondition existence, polarity and subjects are structural; the query does not require interpreting the expression. |
| CBQ-03 | Core | Which mandatory requirements must be satisfied before the migration or before a migration step can proceed? | 4 | 2 | AQ-P | PreMigrationRequirement and mandatory are structural, but requirement details are textual notes. |
| CBQ-04 | Core | Which migration items receive automation or operator/tool support, and what level of support is provided? | 16 | 14 | AQ-D | AutomationDegree distinguishes FullAutomation, OperatorHelp, and NoDirectMapping structurally. |
| CBQ-05 | Core | Which temporary compatibility or coexistence mechanisms are used during migration, and which of them require later cleanup? | 2 | 2 | AQ-D | Bridge and cleanupRequired are first-class. |
| CBQ-06 | Core | Which source capabilities or properties are intended to be preserved during migration? | 2 | 2 | AQ-D | Preservation is first-class; temporary Vue 2 compatibility behavior and Options API continuity are modeled explicitly. |
| CBQ-07 | Core | Which migration items introduce semantic effects such as behavioral changes, removed/deprecated support, and changed defaults? | 44 | 31 | AQ-P | SemanticEffect.kind is structural, while detailed effect semantics remain textual. |
| CBQ-08 | Core | Which migration items require an explicit ordered migration procedure, and what steps constitute that procedure? | 14 | 10 | AQ-P | Strategy/Step ordering is structural while descriptions remain textual. |
| VUE-EBQ-01 | Extended | Which Vue 2 globally scoped APIs or configuration mechanisms become application-scoped in Vue 3? | 8 | 2 | AQ-D | Tests the source-to-target scoping shift from the global Vue constructor to application instances. |
| VUE-EBQ-02 | Extended | Which parts of the migration-build configuration can be staged per component, and which compatibility settings depend on compiler/build configuration? | 5 | 5 | AQ-P | Tests @vue/compat's global/per-component/compiler configuration granularity; exact scope rules remain textual. |
| VUE-EBQ-03 | Extended | Which documented migration change is explicitly not surfaced by migration-build runtime warnings and therefore requires proactive project-wide inspection? | 1 | 2 | AQ-P | Tests the transition-class diagnostic gap, a property not first-class in SMDSL. |
| VUE-EBQ-04 | Extended | Which Vue 2 runtime configuration concerns move to compiler-time or build-time configuration in Vue 3? | 4 | 3 | AQ-P | Tests migration knowledge in which the configuration phase itself changes. |
| VUE-EBQ-05 | Extended | Which migration guidance is sensitive to the specific Vue 3 target version? | 1 | 1 | AQ-P | Tests the Vue 3.0–3.4 versus 3.5+ array-watch guidance; version ranges remain textual conditions. |
| VUE-EBQ-06 | Extended | Which documented conditions can block or materially constrain use of the Vue 3 migration build? | 4 | 2 | AQ-P | Tests eligibility constraints involving internal APIs, IE11, SSR, and incompatible dependencies. |
| VUE-EBQ-07 | Extended | Which official framework-level recommendations are optional ecosystem modernizations rather than mandatory Vue-core migration steps? | 4 | 1 | AQ-P | Tests recommendation modality and prevents Vite/Pinia/VitePress/vue-tsc from being treated as mandatory core migration correspondences. |

### Vue-specific Extended Benchmark Queries
**VUE-EBQ-01 — Which Vue 2 globally scoped APIs or configuration mechanisms become application-scoped in Vue 3?**  
Reference MKIs: `VUE-MKI-016;VUE-MKI-017;VUE-MKI-018;VUE-MKI-019;VUE-MKI-020;VUE-MKI-021;VUE-MKI-022;VUE-MKI-024`.  
Purpose: Tests the source-to-target scoping shift from the global Vue constructor to application instances.

**VUE-EBQ-02 — Which parts of the migration-build configuration can be staged per component, and which compatibility settings depend on compiler/build configuration?**  
Reference MKIs: `VUE-MKI-003;VUE-MKI-009;VUE-MKI-010;VUE-MKI-026;VUE-MKI-059`.  
Purpose: Tests @vue/compat's global/per-component/compiler configuration granularity; exact scope rules remain textual.

**VUE-EBQ-03 — Which documented migration change is explicitly not surfaced by migration-build runtime warnings and therefore requires proactive project-wide inspection?**  
Reference MKIs: `VUE-MKI-082`.  
Purpose: Tests the transition-class diagnostic gap, a property not first-class in SMDSL.

**VUE-EBQ-04 — Which Vue 2 runtime configuration concerns move to compiler-time or build-time configuration in Vue 3?**  
Reference MKIs: `VUE-MKI-026;VUE-MKI-058;VUE-MKI-059;VUE-MKI-102`.  
Purpose: Tests migration knowledge in which the configuration phase itself changes.

**VUE-EBQ-05 — Which migration guidance is sensitive to the specific Vue 3 target version?**  
Reference MKIs: `VUE-MKI-070`.  
Purpose: Tests the Vue 3.0–3.4 versus 3.5+ array-watch guidance; version ranges remain textual conditions.

**VUE-EBQ-06 — Which documented conditions can block or materially constrain use of the Vue 3 migration build?**  
Reference MKIs: `VUE-MKI-004;VUE-MKI-005;VUE-MKI-006;VUE-MKI-014`.  
Purpose: Tests eligibility constraints involving internal APIs, IE11, SSR, and incompatible dependencies.

**VUE-EBQ-07 — Which official framework-level recommendations are optional ecosystem modernizations rather than mandatory Vue-core migration steps?**  
Reference MKIs: `VUE-MKI-089;VUE-MKI-090;VUE-MKI-092;VUE-MKI-093`.  
Purpose: Tests recommendation modality and prevents Vite/Pinia/VitePress/vue-tsc from being treated as mandatory core migration correspondences.

## 5. Modeling Decision Record

### VUE-MD-001 — How should @vue/compat be represented?
- **MKI(s):** VUE-MKI-001;VUE-MKI-014
- **Alternatives:** Transformation only | Bridge | Preservation only
- **Chosen representation:** Bridge plus a Transformation into the compatibility phase and a temporary Preservation
- **Rationale:** The official guide presents @vue/compat as a temporary compatibility layer used during staged migration and explicitly expects eventual removal.
- **Evidence:** VUE-ESL-002;VUE-ESL-003

### VUE-MD-002 — How should Vue.prototype migration be represented?
- **MKI(s):** VUE-MKI-022
- **Alternatives:** Single direct target | Multiple target alternatives | NoDirectMapping
- **Chosen representation:** Transformation with multiple target features and an applicability condition
- **Rationale:** The official guide offers app.config.globalProperties and application provide/inject for different intents.
- **Evidence:** VUE-ESL-006

### VUE-MD-003 — How should Vue.extend be represented?
- **MKI(s):** VUE-MKI-023
- **Alternatives:** Direct Transformation | NoDirectMapping | Deletion
- **Chosen representation:** Transformation whose complexity is NoDirectMapping
- **Rationale:** The source idiom can map to plain options, defineComponent, or extends depending on why Vue.extend was used; no single semantic target applies.
- **Evidence:** VUE-ESL-006

### VUE-MD-004 — How should new target-only capabilities such as multiple v-model bindings be represented?
- **MKI(s):** VUE-MKI-034;VUE-MKI-035;VUE-MKI-092;VUE-MKI-101
- **Alternatives:** Transformation | Target Feature only | Force an Addition-like mapping
- **Chosen representation:** Target Feature only; evaluate as partial RA because SMDSL has no first-class Addition relation
- **Rationale:** These are target capabilities/recommendations, not source-to-target replacements; forcing a Transformation would misstate the evidence.
- **Evidence:** VUE-ESL-008;VUE-ESL-037;VUE-ESL-001

### VUE-MD-005 — How should .native removal and the new emits/fallthrough semantics be decomposed?
- **MKI(s):** VUE-MKI-040;VUE-MKI-041
- **Alternatives:** One Transformation | Transformation plus SemanticEffect | NoDirectMapping
- **Chosen representation:** Transformation plus SemanticEffect
- **Rationale:** The migration includes both a structural API change and a risk of duplicate native/emitted events when event contracts are not declared.
- **Evidence:** VUE-ESL-012;VUE-ESL-015

### VUE-MD-006 — How should functional component migration be represented?
- **MKI(s):** VUE-MKI-044;VUE-MKI-045
- **Alternatives:** Direct to plain function only | Direct to stateful component only | Transformation with multiple targets
- **Chosen representation:** Transformation with multiple target features and operator help
- **Rationale:** The official guide allows plain functions but recommends stateful components when special functional semantics are unnecessary.
- **Evidence:** VUE-ESL-013

### VUE-MD-007 — Is binding.instance a direct replacement for directive binding.expression?
- **MKI(s):** VUE-MKI-064;VUE-MKI-065
- **Alternatives:** Direct Transformation | NoDirectMapping
- **Chosen representation:** NoDirectMapping
- **Rationale:** binding.expression and binding.instance expose different information; code depending on expression text cannot be mechanically mapped to instance access.
- **Evidence:** VUE-ESL-027

### VUE-MD-008 — How should version-dependent array watch guidance be represented?
- **MKI(s):** VUE-MKI-069;VUE-MKI-070
- **Alternatives:** Separate target features only | ApplicabilityCondition with textual version rule | Metamodel extension
- **Chosen representation:** Transformation with ApplicabilityCondition text plus target features for deep/deep:1
- **Rationale:** The current metamodel has no first-class version-range construct, so the version threshold remains textual.
- **Evidence:** VUE-ESL-033

### VUE-MD-009 — How should removed instance Events API be modeled?
- **MKI(s):** VUE-MKI-072;VUE-MKI-073;VUE-MKI-074
- **Alternatives:** Deletion | Direct transformation to external emitter | NoDirectMapping with approximation
- **Chosen representation:** NoDirectMapping with external emitter approximation
- **Rationale:** The guide explicitly says there is no migration path for self-listening via the removed API; an external emitter is a design alternative, not a Vue-native equivalent.
- **Evidence:** VUE-ESL-022

### VUE-MD-010 — How should removed filters be modeled?
- **MKI(s):** VUE-MKI-075;VUE-MKI-076
- **Alternatives:** Deletion | Direct Transformation | NoDirectMapping with alternatives
- **Chosen representation:** NoDirectMapping with methods/computed or global helper approximations
- **Rationale:** The target has no filter syntax; several ordinary-JavaScript alternatives are recommended according to scope.
- **Evidence:** VUE-ESL-023

### VUE-MD-011 — How should inline-template removal be represented?
- **MKI(s):** VUE-MKI-077
- **Alternatives:** Deletion only | Transformation to a single construct | NoDirectMapping / restructuring
- **Chosen representation:** NoDirectMapping / restructuring
- **Rationale:** The guide requires redesign using supported component/template organization rather than a one-to-one API replacement.
- **Evidence:** VUE-ESL-024

### VUE-MD-012 — How should $children removal be represented?
- **MKI(s):** VUE-MKI-078
- **Alternatives:** Direct to refs | Direct to props/events | NoDirectMapping with alternatives
- **Chosen representation:** NoDirectMapping with refs or explicit communication alternatives
- **Rationale:** Replacement depends on the original reason for traversing child instances.
- **Evidence:** VUE-ESL-025;VUE-ESL-039

### VUE-MD-013 — Should transition class renames be FullAutomation?
- **MKI(s):** VUE-MKI-081;VUE-MKI-082
- **Alternatives:** FullAutomation | OperatorHelp
- **Chosen representation:** OperatorHelp
- **Rationale:** The rename is mechanical, but the migration guide explicitly requires proactive project-wide inspection and the official codemod roadmap does not present this transformation as implemented.
- **Evidence:** VUE-ESL-003;VUE-ESL-030;VUE-ESL-045

### VUE-MD-014 — Should adopting Composition API be modeled as a required migration?
- **MKI(s):** VUE-MKI-100;VUE-MKI-101
- **Alternatives:** Required Transformation | Optional target modernization | Preserve Options API
- **Chosen representation:** Preserve Options API; keep Composition API as optional target capability
- **Rationale:** Current Vue documentation continues to support Options API; the migration overview lists Composition API as a notable feature rather than a mandatory replacement.
- **Evidence:** VUE-ESL-001;VUE-ESL-042

## 6. Modeling Activity Record
- **VUE-ACT-01 / Evidence Extraction Time (T1)** — Time spent: 31 minutes.
- **VUE-ACT-02 / SMDSL Construction Time (T2)** — Time spent: 52 minutes.


## Preliminary evaluation profile
- **RA:** 31 RA-F (29.8%), 73 RA-P (70.2%), 0 RA-T, 0 RA-U.
- **SE:** 253 SE-2 (71.7%), 96 SE-1 (27.2%), 4 SE-0 (1.1%) across 353 applicable facet occurrences.
- **KC:** 12 multi-source concerns; 12 have MR=1 (CCR=100.0%). Median SD=4.5; maximum SD=9.
- **AQ (Core):** 5 AQ-D, 3 AQ-P, 0 AQ-N; median core QSB=9.5.
- **AQ (Extended):** 1 AQ-D, 6 AQ-P, 0 AQ-N.
- **MO estimates using the supplied timing convention:** T1 lower bound ≈ 31 min; T2 construction estimate ≈ 52 min.

### Strict findings exposed by this case
- The current metamodel can represent target capabilities as Features, but it has no first-class `Addition`-like correspondence. New Vue 3 capabilities such as multiple `v-model` bindings are therefore only partially explicit as migration knowledge.
- Applicability is first-class as `ApplicabilityCondition`, but version ranges and most decision logic remain textual expressions.
- `Bridge` fits `@vue/compat` closely: it is temporary, supports staged coexistence, and has a documented cleanup point.
- Several apparently mechanical changes still require `OperatorHelp` under a strict automation interpretation because official tooling does not establish a reliable fully automated transformation.
- `SemanticEffect` is necessary for changes such as directive precedence, data merge depth, attribute coercion, array-watch semantics, mount-container behavior, and listener fallthrough; however, detailed effect meaning remains in rationale text.
