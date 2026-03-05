package com.example.contracts.doclet;

import com.sun.source.doctree.DocTree;
import jdk.javadoc.doclet.Taglet;

import javax.lang.model.element.Element;
import java.util.List;
import java.util.Set;

/**
 * Clase base para etiquetas de contratos de programación.
 */
public abstract class ContractTaglet implements Taglet {
    
    private final String name;
    private final String header;

    protected ContractTaglet(String name, String header) {
        this.name = name;
        this.header = header;
    }

    @Override
    public Set<Location> getAllowedLocations() {
        return Set.of(Location.TYPE, Location.CONSTRUCTOR, Location.METHOD);
    }

    @Override
    public boolean isInlineTag() {
        return false;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString(List<? extends DocTree> tags, Element element) {
        if (tags.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("<dt><span class=\"simpleTagLabel\">")
          .append(header)
          .append(":</span></dt>");
        
        for (DocTree tag : tags) {
            sb.append("<dd>")
              .append(tag.toString().replace("@" + name, "").trim())
              .append("</dd>");
        }
        
        return sb.toString();
    }
}
