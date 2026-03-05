package com.example.contracts.doclet;

import jdk.javadoc.doclet.Taglet;
import javax.lang.model.element.Element;
import com.sun.source.doctree.DocTree;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Clase encargada de registrar todas las etiquetas de contrato.
 * Implementa Taglet para evitar ClassCastException, aunque su función principal es el registro.
 */
public class ContractTaglets implements Taglet {
    
    public static void register(Map<String, Taglet> tagletMap) {
        tagletMap.put("pre", new PreConditionTaglet());
        tagletMap.put("post", new PostConditionTaglet());
        tagletMap.put("inv", new InvariantTaglet());
        tagletMap.put("throwsContract", new ThrowsContractTaglet());
    }

    @Override
    public Set<Location> getAllowedLocations() {
        return Set.of();
    }

    @Override
    public boolean isInlineTag() {
        return false;
    }

    @Override
    public String getName() {
        return "ContractTagletsRegisterer";
    }

    @Override
    public String toString(List<? extends DocTree> tags, Element element) {
        return "";
    }
}
