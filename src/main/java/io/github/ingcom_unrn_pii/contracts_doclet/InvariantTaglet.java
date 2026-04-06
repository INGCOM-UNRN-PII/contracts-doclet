package io.github.ingcom_unrn_pii.contracts_doclet;

/**
 * Taglet para documentar invariantes en una clase o interfaz.
 * <p>
 * Representa la etiqueta {@code @inv} que describe propiedades que siempre deben ser ciertas.
 * </p>
 */
public class InvariantTaglet extends ContractTaglet {
    /**
     * Crea un nuevo InvariantTaglet para documentar invariantes.
     */
    public InvariantTaglet() {
        super("inv", "Invariantes");
    }
}
