package com.example.contracts.doclet;

import jdk.javadoc.doclet.Taglet;
import java.util.Map;

/**
 * Clase encargada de registrar todas las etiquetas de contrato.
 * Se puede usar en javadoc con: -taglet com.example.contracts.doclet.ContractTaglets
 */
public class ContractTaglets {
    public static void register(Map<String, Taglet> tagletMap) {
        addTaglet(tagletMap, new PreConditionTaglet());
        addTaglet(tagletMap, new PostConditionTaglet());
        addTaglet(tagletMap, new InvariantTaglet());
        addTaglet(tagletMap, new ThrowsContractTaglet());
    }

    private static void addTaglet(Map<String, Taglet> tagletMap, Taglet taglet) {
        tagletMap.put(taglet.getName(), taglet);
    }
}
