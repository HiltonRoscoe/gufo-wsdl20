# gUFO-WSDL 2.0

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/wsdl#`. Turtle prefix `wsdl`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Pinned editions: Web Services Description Language (WSDL) Version 2.0 Part 1: Core Language and Part 2: Adjuncts, W3C Recommendations 26 June 2007, in `references/`. The Proposed Recommendations of 23 May 2007 are earlier editions, cited and not imported. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `wsdl:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned edition (PDF files are gitignored)
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/foundational-abox.ttl Phase 1 examples. Empty
ontology/components.ttl        component model. Imports the infoset and IRI
ontology/adjuncts.ttl          patterns, styles, SOAP and HTTP binding extensions
ontology/examples.ttl          one description, service, and endpoint
ontology/alignment.ttl         markup:alignsWith for the description and the XML element
ontology/citations.ttl         edition rows. Imports the citation vocabulary
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one coverage entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/                            competency-question catalogs the gate executes
docs/clause-map.md             clause to phase map, written before any class
eventb/                         Camille developments and the coverage registry
tests are under src/test/java
skills/ontology-inconsistency-triage/
skills/eventb-spec-reading/
ci/gate.ps1
```

## Event-B

The closure for a pattern or an HTTP binding sentence is `ontology/adjuncts.ttl`. That module imports the component model, and through it the infoset and IRI modules. Markup is imported by the spine. SOAP, XML Schema, XML, and Namespaces are not imported. gufo-markup, gufo-rfc3987-iri, and gufo-infoset are already on main. None of the three has an Event-B model, and this development does not restate them.

Camille sources are under `eventb/`. The registry is `eventb/behavior-coverage.ttl`. It imports `https://hiltonroscoe.com/ns/gufo/eventb-coverage#`. The reasoned modules do not. The Rodin job is not a required check.

`eventb/fault-termination/` is clause MEPTermination-2006: generating a fault terminates the exchange, for every fault rule. `eventb/in-only/` is clause 2-3-1-in-only-message-exchange-pattern: the in-only pattern receives one message whose direction is in. Section 2.3.2 repeats that reception. `eventb/http-method/` is clause 6-4-1-http-method-selection, the same sentence as assertion HTTPBinding-2083: the request method is the binding operation's method, else the binding default, else GET when the operation is safe, else POST.

A fault propagated at most once for each triggering message is recorded. The checker rejects `done ≔ done∪{message}`. The HTTP request IRI is recorded. The checker rejects `request ≔ location^address`. Those sentences are not replaced by flags.


Write the clause map before adding a class. Generation declares no domain class. Do not fill the empty spine with a `gufo:Kind` of `gufo:Object`. For each construct that also exists in another ontology, record import, subclass, alignment, citation, or a shared third ontology in the module comment before the axiom. Modules of this specification import one another. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
