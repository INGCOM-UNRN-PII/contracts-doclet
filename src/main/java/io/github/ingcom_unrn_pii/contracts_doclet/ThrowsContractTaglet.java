package io.github.ingcom_unrn_pii.contracts_doclet;

/**
 * Taglet para documentar excepciones específicas lanzadas por fallos de contrato.
 * <p>
 * Representa la etiqueta {@code @throwsContract} para indicar qué excepción ocurre si falla un contrato.
 * </p>
 */
public class ThrowsContractTaglet extends ContractTaglet {
    /**
     * Crea un nuevo ThrowsContractTaglet para documentar excepciones de contrato.
     */
    public ThrowsContractTaglet() {
        super("throwsContract", "Excepciones de Contrato");
    }
}
