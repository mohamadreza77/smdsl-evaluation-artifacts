# Vue 2 → Vue 3 CBQ-01 Post-Freeze Harmonization Note

**Status:** focused post-freeze protocol harmonization.

The v7 Vue case had been frozen before the cross-case operational meaning of CBQ-01 was clarified explicitly as:

> **A source capability has no direct target equivalent when the target platform/framework contract does not provide that capability as a direct counterpart. Explicit removal from the target contract is sufficient evidence. A redesign, workaround, approximation, or alternative mechanism does not become a direct equivalent.**

The registered Vue corpus was rechecked under that definition without expanding the corpus. Four already-scored MKIs were under-classified for CBQ-01:

- `VUE-MKI-023` — Vue 3 removes the component-constructor concept behind `Vue.extend`; `createApp`, `defineComponent`, and `extends` are intent-specific migration paths, not a direct constructor counterpart.
- `VUE-MKI-116` — intentionally reusing conditional branches through identical keys is no longer supported; removing keys or making them unique abandons the old forced-reuse capability.
- `VUE-MKI-118` — `Vue.config.keyCodes` custom alias configuration is no longer supported; named key modifiers / direct `event.key` checks are alternatives, not a replacement configuration capability.
- `VUE-MKI-083` — transition-root external toggling is removed; the guide describes moving the condition inside as achieving a similar effect, not restoring the same behavior.

### Rechecked but not added

The clarified definition does **not** mean that every removed symbol belongs in CBQ-01. Items with a direct capability-level successor remain ordinary Transformations. Examples include `Vue.set`/`Vue.delete` (Proxy reactivity preserves the underlying mutation capability), component `model`/`.sync` (argument-based `v-model`), `.native` (listener/fallthrough behavior), functional-component syntax, `$scopedSlots`→`$slots`, `$listeners`→`$attrs`, `propsData`→`createApp` root props, lifecycle-event `hook:`→`vue:` listeners, and the removed directive `update` hook→`updated`. IE11 support remains an eligibility/baseline constraint rather than a source-feature correspondence for CBQ-01.

### Modeling action

The existing migration Transformations were retained because they represent the documented redesign/repair paths. A separate no-target `NoDirectMapping` was added for each removed capability, following the same capability-versus-alternative distinction used in the harmonized evaluation framework. No new ESL, MKI, concern, or query was introduced.

### Metric impact

- CBQ-01 answer set: **14 → 18 MKIs**
- CBQ-01 QSB: **12 → 15**
- Core QSB vector: **[15, 25, 3, 22, 2, 7, 26, 16]**
- Core QSB median: **15.5**
- RA / SE / KC / MD count: **unchanged**
- Features: **210 → 211** (one source feature added to distinguish same-key forced reuse from manual keys generally)
- Transformations: **80 → 84**
- NoDirectMapping: **14 → 18**
- Total AutomationDegree instances: **80 → 84**

This patch should be treated as a transparent protocol-harmonization revision of the previously frozen Vue case and explicitly checked in the final all-case cross-case audit.
