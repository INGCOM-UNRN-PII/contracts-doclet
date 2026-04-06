package io.github.ingcom_unrn_pii.contracts_doclet;

import com.sun.source.doctree.DocTree;
import jdk.javadoc.doclet.Taglet;

import javax.lang.model.element.Element;
import java.util.List;
import java.util.Set;

/**
 * Clase base abstracta para la implementación de etiquetas personalizadas (Taglets)
 * orientadas a contratos de programación (Design by Contract).
 * <p>
 * Esta clase gestiona el renderizado común de las etiquetas en formato HTML
 * dentro del proceso de generación de Javadoc.
 * </p>
 *
 * @author Gemini CLI
 * @version 1.0.0
 */
public abstract class ContractTaglet implements Taglet {
    
    /** El nombre técnico de la etiqueta (ej: "pre"). */
    private final String name;
    /** El encabezado que se mostrará en el HTML (ej: "Precondiciones"). */
    private final String header;

    /**
     * Construye un nuevo Taglet de contrato.
     * 
     * @param name Nombre de la etiqueta sin el prefijo '@'.
     * @param header Título descriptivo para la sección de documentación.
     */
    protected ContractTaglet(String name, String header) {
        this.name = name;
        this.header = header;
    }

    /**
     * Define dónde se puede usar esta etiqueta. Por defecto en Tipos, Constructores y Métodos.
     * 
     * @return Conjunto de localizaciones permitidas.
     */
    @Override
    public Set<Location> getAllowedLocations() {
        return Set.of(Location.TYPE, Location.CONSTRUCTOR, Location.METHOD);
    }

    /**
     * Indica si la etiqueta es de tipo inline (dentro del texto).
     * 
     * @return false, ya que son etiquetas de bloque.
     */
    @Override
    public boolean isInlineTag() {
        return false;
    }

    /**
     * Devuelve el nombre de la etiqueta.
     * 
     * @return El nombre (ej: "pre").
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Renderiza la lista de etiquetas encontradas en un elemento a una cadena HTML.
     * <p>
     * Formatea las etiquetas dentro de una lista de definición {@code <dl>} de Javadoc
     * utilizando etiquetas {@code <dt>} para el título y {@code <dd>} para cada entrada.
     * </p>
     *
     * @param tags Lista de etiquetas encontradas.
     * @param element El elemento del código que contiene las etiquetas.
     * @return Representación HTML de las etiquetas de contrato.
     */
    @Override
    public String toString(List<? extends DocTree> tags, Element element) {
        if (tags == null || tags.isEmpty()) {
            return "";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("<dt><span class=\"simpleTagLabel\">")
          .append(header)
          .append(":</span></dt>");
        
        for (DocTree tag : tags) {
            String content = tag.toString().replace("@" + name, "").trim();
            if (!content.isEmpty()) {
                sb.append("<dd>")
                  .append(content)
                  .append("</dd>");
            }
        }
        
        return sb.toString();
    }
}
