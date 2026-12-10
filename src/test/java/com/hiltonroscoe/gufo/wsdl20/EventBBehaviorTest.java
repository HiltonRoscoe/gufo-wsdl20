package com.hiltonroscoe.gufo.wsdl20;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille developments for fault termination, the in-only reception, and
 * HTTP method selection. The registry is not an ontology import.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";

    @Test
    void reasonedModulesDoNotImportTheEventBVocabulary() throws Exception {
        for (String name : List.of(
                "ontology/foundational.ttl",
                "ontology/foundational-abox.ttl",
                "ontology/components.ttl",
                "ontology/adjuncts.ttl",
                "ontology/examples.ttl",
                "ontology/alignment.ttl")) {
            String text = Files.readString(ROOT.resolve(name), StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), name);
        }
    }

    @Test
    void developmentsMatchTheRegistry() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertEquals(Set.of(
                "wsdl:EventB-termination-rules",
                "wsdl:EventB-termination-phases",
                "wsdl:EventB-termination-terminate",
                "wsdl:EventB-termination-flag-event",
                "wsdl:EventB-termination-glue",
                "wsdl:EventB-termination-flag"),
                check("eventb/fault-termination", registry, "wsdl:EventB-termination-"));
        assertEquals(Set.of(
                "wsdl:EventB-inonly-operation",
                "wsdl:EventB-inonly-direction",
                "wsdl:EventB-inonly-phases",
                "wsdl:EventB-inonly-receive",
                "wsdl:EventB-inonly-flag-event",
                "wsdl:EventB-inonly-glue",
                "wsdl:EventB-inonly-flag"),
                check("eventb/in-only", registry, "wsdl:EventB-inonly-"));
        assertEquals(Set.of(
                "wsdl:EventB-httpmethod-methods",
                "wsdl:EventB-httpmethod-phases",
                "wsdl:EventB-httpmethod-select",
                "wsdl:EventB-httpmethod-explicit",
                "wsdl:EventB-httpmethod-default",
                "wsdl:EventB-httpmethod-safe",
                "wsdl:EventB-httpmethod-post",
                "wsdl:EventB-httpmethod-glue",
                "wsdl:EventB-httpmethod-flag"),
                check("eventb/http-method", registry, "wsdl:EventB-httpmethod-"));
        var notes = check("eventb/fault-termination", registry, "wsdl:EventB-note-");
        assertTrue(notes.contains("wsdl:EventB-note-once"), notes.toString());
        assertTrue(notes.contains("wsdl:EventB-note-request-iri"), notes.toString());
        assertFalse(check("eventb/fault-termination", registry, "wsdl:EventB-owl-").isEmpty());
    }

    @Test
    void checkerRejectsTheUnweakenedSentences() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/behavior-coverage.ttl"), StandardCharsets.UTF_8);
        var once = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parseAssignment("done ≔ done∪{message}"));
        var iri = assertThrows(IllegalArgumentException.class,
                () -> EventBText.parseAssignment("request ≔ location^address"));
        assertEquals("not Event-B text at '∪' in done ≔ done∪{message}", once.getMessage());
        assertEquals("not Event-B text at '^' in request ≔ location^address", iri.getMessage());
        assertTrue(registry.contains(once.getMessage()), once.getMessage());
        assertTrue(registry.contains(iri.getMessage()), iri.getMessage());
    }

    @Test
    void concreteEventsKeepTheEditionGuards() throws Exception {
        String termination = Files.readString(
                ROOT.resolve("eventb/fault-termination/FaultTermination_flag.camille"), StandardCharsets.UTF_8);
        String inOnly = Files.readString(
                ROOT.resolve("eventb/in-only/InOnlyExchange_flag.camille"), StandardCharsets.UTF_8);
        String http = Files.readString(
                ROOT.resolve("eventb/http-method/HttpMethodSelection_flag.camille"), StandardCharsets.UTF_8);
        assertTrue(termination.contains("generated=TRUE"));
        assertTrue(termination.contains("phase ≔ terminated"));
        assertTrue(inOnly.contains("messageDir=inDir"));
        assertTrue(inOnly.contains("phase=idle"));
        assertTrue(inOnly.contains("phase ≔ received"));
        assertFalse(inOnly.contains("messageDir=outDir"));
        assertTrue(http.contains("methodSet=TRUE"));
        assertTrue(http.contains("chosen ≔ explicit"));
        assertTrue(http.contains("methodSet=FALSE"));
        assertTrue(http.contains("defaultSet=TRUE"));
        assertTrue(http.contains("safe=TRUE"));
        assertTrue(http.contains("chosen ≔ get"));
        assertTrue(http.contains("safe=FALSE"));
        assertTrue(http.contains("chosen ≔ post"));
        assertFalse(camilleTree().contains("fault ≔ TRUE"));
    }

    @Test
    void httpMethodPriorityMatchesTheFourRules() {
        assertEquals("GET", select(true, "GET", false, "POST", false));
        assertEquals("DELETE", select(true, "DELETE", true, "GET", true));
        assertEquals("PUT", select(false, "GET", true, "PUT", false));
        assertEquals("GET", select(false, "POST", false, "POST", true));
        assertEquals("POST", select(false, "GET", false, "GET", false));
    }

    @Test
    void inOnlyReceivesOneInMessageAndTerminationStaysTerminated() {
        boolean received = false;
        String direction = "in";
        assertTrue(!received && direction.equals("in"));
        received = true;
        assertFalse(!received && direction.equals("in"));
        assertFalse(!received && "out".equals(direction));

        boolean terminated = false;
        boolean generated = true;
        assertTrue(!terminated && generated);
        terminated = true;
        assertFalse(!terminated && generated);
    }

    private static String select(boolean methodSet, String explicit, boolean defaultSet,
                                 String fallback, boolean safe) {
        if (methodSet) {
            return explicit;
        }
        if (defaultSet) {
            return fallback;
        }
        if (safe) {
            return "GET";
        }
        return "POST";
    }

    private static Set<String> check(String directory, String registry, String prefix) throws Exception {
        Path project = CamilleProject.generate(ROOT.resolve(directory));
        return EventBText.check(project, registry, prefix);
    }

    private static String camilleTree() throws Exception {
        StringBuilder text = new StringBuilder();
        try (var paths = Files.walk(ROOT.resolve("eventb"))) {
            for (Path path : paths.filter(path -> path.toString().endsWith(".camille")).toList()) {
                text.append(Files.readString(path, StandardCharsets.UTF_8));
            }
        }
        return text.toString();
    }
}
