package io.github.ingcom_unrn_pii.contracts_doclet;

/**
 * Taglet para documentar precondiciones de un método o constructor.
 * <p>
 * Representa la etiqueta {@code @pre} que describe los requisitos previos para ejecutar un método.
 * </p>
 */
public class PreConditionTaglet extends ContractTaglet {
    /**
     * Crea un nuevo PreConditionTaglet para documentar precondiciones.
     */
    public PreConditionTaglet() {
        super("pre", "Precondiciones");
    }
}
