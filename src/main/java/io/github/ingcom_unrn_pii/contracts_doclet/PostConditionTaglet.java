package io.github.ingcom_unrn_pii.contracts_doclet;

/**
 * Taglet para documentar postcondiciones de un método o constructor.
 * <p>
 * Representa la etiqueta {@code @post} que describe el estado esperado tras la ejecución correcta.
 * </p>
 */
public class PostConditionTaglet extends ContractTaglet {
    /**
     * Crea un nuevo PostConditionTaglet para documentar postcondiciones.
     */
    public PostConditionTaglet() {
        super("post", "Postcondiciones");
    }
}
