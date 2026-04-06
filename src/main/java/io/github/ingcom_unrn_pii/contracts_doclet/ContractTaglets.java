package io.github.ingcom_unrn_pii.contracts_doclet;

import jdk.javadoc.doclet.Taglet;
import javax.lang.model.element.Element;
import com.sun.source.doctree.DocTree;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Clase encargada de registrar todas las etiquetas de contrato de forma centralizada.
 * <p>
 * Permite usar un solo parámetro en el comando javadoc:
 * {@code -taglet io.github.ingcom_unrn_pii.contracts_doclet.ContractTaglets}
 * para habilitar automáticamente @pre, @post, @inv y @throwsContract.
 * </p>
 */
public class ContractTaglets implements Taglet {
    
    /**
     * Registra las etiquetas de contrato en el mapa de taglets proporcionado por el doclet.
     * 
     * @param tagletMap Mapa donde se registrarán las etiquetas personalizadas.
     */
    public static void register(Map<String, Taglet> tagletMap) {
        tagletMap.put("pre", new PreConditionTaglet());
        tagletMap.put("post", new PostConditionTaglet());
        tagletMap.put("inv", new InvariantTaglet());
        tagletMap.put("throwsContract", new ThrowsContractTaglet());
    }

    /**
     * @return Conjunto vacío ya que es una clase de registro.
     */
    @Override
    public Set<Location> getAllowedLocations() {
        return Set.of();
    }

    /**
     * @return false por defecto.
     */
    @Override
    public boolean isInlineTag() {
        return false;
    }

    /**
     * @return Nombre identificador del registrador.
     */
    @Override
    public String getName() {
        return "ContractTagletsRegisterer";
    }

    /**
     * @return Cadena vacía para no renderizarse a sí misma.
     */
    @Override
    public String toString(List<? extends DocTree> tags, Element element) {
        return "";
    }
}
