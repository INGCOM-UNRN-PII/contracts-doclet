package io.github.ingcom_unrn_pii.contracts_doclet;

import com.sun.source.doctree.DocTree;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para validar el comportamiento base de las etiquetas de contrato.
 */
class ContractTagletTest {

    /**
     * Prueba que toString devuelve una cadena vacía cuando no hay etiquetas.
     */
    @Test
    void testToStringWithEmptyTags() {
        PreConditionTaglet taglet = new PreConditionTaglet();
        String result = taglet.toString(Collections.emptyList(), null);
        assertEquals("", result, "Debe ser vacío si no hay etiquetas");
    }

    /**
     * Prueba los nombres de las etiquetas.
     */
    @Test
    void testTagletNames() {
        assertEquals("pre", new PreConditionTaglet().getName());
        assertEquals("post", new PostConditionTaglet().getName());
        assertEquals("inv", new InvariantTaglet().getName());
        assertEquals("throwsContract", new ThrowsContractTaglet().getName());
    }
}
