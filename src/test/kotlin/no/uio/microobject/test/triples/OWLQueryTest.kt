package no.uio.microobject.test.triples

import no.uio.microobject.test.MicroObjectTest
import org.semanticweb.HermiT.Configuration
import org.semanticweb.HermiT.Reasoner
import org.semanticweb.owlapi.reasoner.OWLReasoner
import kotlin.test.assertEquals

class OWLQueryTest: MicroObjectTest() {
    init {
        val (interpreter,_) = initInterpreter("persons", StringLoad.RES)

        val q1 = "<smol:Class>"
        val q2 = "<prog:List>"
        val q3 = "<prog:Person>"
        val q4 = "<prog:Marriage>"
        executeUntilBreak(interpreter)

        "OWL query 1" {
            val s = interpreter.owlQuery(q1)
            assertEquals(8, s.count())
        }
        "OWL query 2" {
            val s = interpreter.owlQuery(q2)
            assertEquals(0, s.count())
        }
        "OWL query 3" {
            val s = interpreter.owlQuery(q3)
            assertEquals(2, s.count()) // No steps, so no persons yet
        }
        "OWL query 4" {
            val s = interpreter.owlQuery(q4)
            assertEquals(1, s.count()) // No steps, so no marriages yet.
        }

        "OWL consistency" {
            val ontology = interpreter.tripleManager.getOntology()
            val reasoner : OWLReasoner = Reasoner(Configuration(), ontology)
            assertEquals(true, reasoner.isConsistent)
        }
    }
}
