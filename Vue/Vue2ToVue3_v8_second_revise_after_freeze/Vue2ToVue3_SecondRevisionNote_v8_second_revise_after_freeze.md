# Vue 2 → Vue 3 Second Revision Note

**Revision:** `v8_second_revise`  
**Date:** 2026-11-22  
**Scope:** targeted cross-case re-adjudication after the first post-freeze CBQ-01 harmonization.

## Governing principle

The six migration cases remain independently evidence-grounded. Cross-case fairness means applying the same evaluation criterion, not forcing identical coding patterns. The existing evaluation protocol already defines SE sufficiently: SE-2 requires dedicated structure to carry the facet's essential meaning; SE-1 applies when important detail remains in free text. No new protocol scoring rule was added.

## Accepted changes

1. **EFFECT/tracing repair:** `VUE-MKI-109` now has an independently justified `EFFECT` facet and a dedicated `SUPPORT_REMOVED` SemanticEffect. `VUE-MKI-103` and `VUE-MKI-104` keep their existing EFFECT facets but now trace to dedicated support-removal effects instead of the unrelated productionTip effect.
2. **Model serialization repair:** the four NoDirectMapping complexity children added in the first post-freeze revision are serialized as unqualified `<complexity>` containment elements, consistent with `Transformation.complexity` in the frozen Ecore and with the rest of the model.
3. **Decision-history repair:** `VUE-MD-003` and `VUE-MD-021` preserve their v7 decision/rationale and append the 2026-11-22 clarification rather than replacing the earlier record.
4. **Item-level SE correction:** `VUE-MKI-048`, `067`, `085`, and `105` change `EFFECT:1 → EFFECT:2`. Their typed effect kind plus specific affected source/target Feature references recover the complete before/after consequence without relying on the rationale.

## Rejected proposed normalizations

`VUE-MKI-038`, `039`, `043`, `057`, and `084` remain `EFFECT:1`. In each case at least one essential part of the consequence is still carried by rationale/step text rather than by the typed effect plus referenced Features alone.

The proposal to give every NoDirectMapping/CBQ-01 item a SUPPORT_REMOVED effect is also rejected. Facet presence is evidence/MKI-driven and is identified before modeling; an NDM does not automatically create an EFFECT facet.

## Resulting profile

- RA: **59 F / 72 P / 0 T / 0 U**
- SE: **324 SE-2 / 95 SE-1 / 5 SE-0** across **424** facets
- CBQ-01: **18 items, QSB 15** (unchanged)
- CBQ-07: **37 items, QSB 26**
- Model: **211 Features, 12 Mappings, 84 Transformations, 35 SemanticEffects, 18 NoDirectMappings**
- KC, all other Core/Extended RASs, and MD count remain unchanged.
