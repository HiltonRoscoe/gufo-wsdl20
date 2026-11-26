package com.hiltonroscoe.gufo.wsdl20;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Component model and adjuncts. Coverage is global.
 * Schema, XML, Namespaces, SOAP, citation, and coverage stay unimported.
 */
class ComponentsGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/wsdl#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void componentsPassTheGlobalGate() throws Exception {
        var files = List.of(
                ROOT.resolve("ontology/components.ttl"),
                ROOT.resolve("ontology/adjuncts.ttl"),
                ROOT.resolve("ontology/examples.ttl"),
                ROOT.resolve("ontology/alignment.ttl"));
        for (Path file : files) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/soap#",
                    "https://hiltonroscoe.com/ns/gufo/xsdstr#",
                    "https://hiltonroscoe.com/ns/gufo/xsddt#",
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/citation#",
                    "https://hiltonroscoe.com/ns/gufo/coverage#")) {
                assertFalse(text.contains("owl:imports <" + iri + ">"), file + " " + iri);
            }
            assertFalse(text.contains("wsdl:Envelope"), file.toString());
            assertFalse(text.contains("wsdl:SoapEnvelope"), file.toString());
            assertFalse(text.contains("wsdl:ElementDeclaration"), file.toString());
        }

        var cqs = CqCatalog.read(ROOT.resolve("cq/components-cq.ttl"));
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = sibling("gufo-markup", "ontology/foundational.ttl");
        Path infoset = sibling("gufo-infoset", "ontology/foundational.ttl");
        Path items = sibling("gufo-infoset", "ontology/information-items.ttl");
        Path iri = sibling("gufo-rfc3987-iri", "ontology/foundational.ttl");
        Path uri = sibling("gufo-rfc3986-uri", "ontology/foundational.ttl");
        for (Path required : List.of(markup, infoset, items, iri, uri)) {
            assertTrue(Files.isRegularFile(required), "sibling ontology is required and was not found: " + required);
        }

        String lock = Files.readString(ROOT.resolve("ci/upstream.lock"), StandardCharsets.UTF_8);
        assertTrue(lock.contains("gufo-markup=9cd022461ae88ef8bef2cfca6b50bdcbe718b3d5"), lock);
        assertTrue(lock.contains("gufo-infoset=79df01ee3c2f90f9bda295dac64bb0a4145d7ff6"), lock);
        assertTrue(lock.contains("gufo-rfc3987-iri=c67d666232c91486a105a09925b79866298dc233"), lock);
        assertTrue(lock.contains("gufo-rfc3986-uri=e6c81c5180e49a55c62c22b25b7f448e4aabeb1f"), lock);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        Path spine = ROOT.resolve("ontology/foundational.ttl");
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup),
                new SupportOntology(NS, spine),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/infoset#", infoset),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/infoset#information-items", items),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/iri#", iri),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/uri#", uri),
                new SupportOntology("https://hiltonroscoe.com/ns/gufo/wsdl#adjuncts",
                        ROOT.resolve("ontology/adjuncts.ttl"))),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static Path sibling(String repo, String relative) {
        return ROOT.resolve("..").resolve(repo).resolve(relative).normalize();
    }
}
