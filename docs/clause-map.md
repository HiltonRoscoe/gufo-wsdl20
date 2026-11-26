# WSDL 2.0 clause map

Pins, written before any domain axiom:

- Web Services Description Language (WSDL) Version 2.0 Part 1: Core Language, W3C Recommendation 26 June 2007, `https://www.w3.org/TR/2007/REC-wsdl20-20070626/`. File `references/REC-wsdl20-20070626.html`.
- Web Services Description Language (WSDL) Version 2.0 Part 2: Adjuncts, W3C Recommendation 26 June 2007, `https://www.w3.org/TR/2007/REC-wsdl20-adjuncts-20070626/`. File `references/REC-wsdl20-adjuncts-20070626.html`.

Namespace `https://hiltonroscoe.com/ns/gufo/wsdl#`. Prefix `wsdl`.

The Proposed Recommendations of 23 May 2007 are earlier editions of these two documents. They are citations. They are not pinned files and they are not imported.

The SOAP 1.1 Binding Working Group Note is not part of this recommendation pair and is not encoded.

## Reference rows

The cited edition is the dated bibliographic entry. A latest-version URL does not make the strings match. Same edition is an import only when no owner axiom is false.

| Document | Cited edition | Modeled edition | Row |
|---|---|---|---|
| XML Schema Part 1: Structures | Second Edition, 28 October 2004 | W3C XML Schema Definition Language (XSD) 1.1 Part 1: Structures, W3C Recommendation 5 April 2012, at `https://hiltonroscoe.com/ns/gufo/xsdstr#` (`8382c64c0db3ab3e34429a59ae107d6497d73014`) | T2. Not an import. Not a subclass. Element declarations and type definitions are not declared in this namespace. |
| XML Schema Part 2: Datatypes | Second Edition, 28 October 2004 | W3C XML Schema Definition Language (XSD) 1.1 Part 2: Datatypes, W3C Recommendation 5 April 2012, at `https://hiltonroscoe.com/ns/gufo/xsddt#` | T2. Not an import. No simple-type class is declared here. |
| XML Information Set | Second Edition, 4 February 2004 (the entry says 24 October 2001, revised 4 February 2004; the this-version document is that Second Edition) | the same string, `https://hiltonroscoe.com/ns/gufo/infoset#` at `79df01ee3c2f90f9bda295dac64bb0a4145d7ff6` | T5. Import. No owner axiom is false of using an element information item as the XML representation. This owner axiom is false of a description component: an element information item is an abstract description of one element. The component is not a subclass. |
| RFC 3987 and RFC 3986 | January 2005 | RFC 3987, January 2005, and RFC 3986, STD 66, January 2005 | T5. Import `https://hiltonroscoe.com/ns/gufo/iri#`. An endpoint address is `iri:IRI`. No second IRI class and no second URI class. The comparison procedure is recorded. |
| XML 1.0 | Fourth Edition, 16 August 2006 | XML 1.0 (Fifth Edition, 26 November 2008), `https://hiltonroscoe.com/ns/gufo/xml#` | T2. Not an import. Not a subclass. This owner axiom is false of a description component: an element is classified by exactly one element type. `markup:alignsWith` names that axiom. |
| Namespaces in XML | Second Edition, 16 August 2006 | Namespaces in XML 1.0 (Third Edition, 8 December 2009), `https://hiltonroscoe.com/ns/gufo/xmlns#` | T2. Not an import. QName resolution is recorded. |
| SOAP 1.2 Part 1 | Messaging Framework (Second Edition), 27 April 2007 | `https://hiltonroscoe.com/ns/gufo/soap#` is not imported | Citation edge. No SOAP envelope, header, body, or fault message class is declared here. The WSDL SOAP binding extension is a WSDL component. |
| XLink | Version 1.0, 27 June 2001 | XML Linking Language (XLink) Version 1.1, W3C Recommendation 6 May 2010 | T2. Not an import. |
| Character Model | Fundamentals, 15 February 2005 | the same recommendation | T4. The recommendation names the document and does not define a character class. Citation. Not an import. |
| XPointer Framework | 25 March 2003 | the XPointer ontology models the framework together with the element() and xmlns() schemes of that date | Citation. The fragment grammar is recorded. Not an import. |
| WSDL 2.0 Proposed Recommendations | 23 May 2007, Part 1 and Part 2 | this ontology models the Recommendations of 26 June 2007 | Earlier editions. Citation. Not an import. |
| gUFO and markup | — | — | The spine imports both. They are not reference-table rows. `markup:alignsWith` stays declared in markup. |

## Phases

| Phase | Module | What it holds |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. gUFO and markup only. No domain class. The rows above are in the comment. |
| P2 | `ontology/components.ttl` | The component model: description, interface, operation, message and fault references, binding, service, endpoint, include, import, and the processor. The XML representation uses the infoset class. Schema components are not redeclared. |
| P2 | `ontology/adjuncts.ttl` | Message exchange patterns, fault propagation rules, operation styles, the safety mark, and the SOAP and HTTP binding extensions. |
| P2 | `ontology/alignment.ttl` | `markup:alignsWith` only. |
| — | `ontology/citations.ttl` | Citation records. Imports the citation vocabulary. The spine does not. |

A description component is not the element that spells it and not the event of exchanging messages. `wsdl:MessageExchange` is that event. `wsdl:WsdlProcessor` is the processor.

`wsdl:BindingType` is a `gufo:Type` and `gufo:categorizes` `wsdl:Binding`. `wsdl:SoapBinding` and `wsdl:HttpBinding` are subclasses of `wsdl:Binding` and instances of `wsdl:BindingType`. There is no local classifies property.

`wsdl:SoapHeaderBlockDeclaration` names a header block in a WSDL binding. It is not a SOAP header message.
