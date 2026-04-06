package io.github.ingcom_unrn_pii.contracts_doclet;

import jdk.javadoc.doclet.Doclet;
import jdk.javadoc.doclet.DocletEnvironment;
import jdk.javadoc.doclet.Reporter;
import jdk.javadoc.doclet.StandardDoclet;

import javax.lang.model.SourceVersion;
import java.util.Locale;
import java.util.Set;

/**
 * Un doclet que extiende el Doclet Estándar pero puede añadir funcionalidad extra
 * o simplemente servir como entrada principal.
 */
public class ContractDoclet extends StandardDoclet {
    
    @Override
    public String getName() {
        return "ContractDoclet";
    }

    @Override
    public void init(Locale locale, Reporter reporter) {
        super.init(locale, reporter);
    }

    @Override
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latest();
    }

    @Override
    public boolean run(DocletEnvironment docEnv) {
        // En un doclet real que delega al estándar, se suele usar StandardDoclet directamente
        // y pasar las opciones de taglets.
        return super.run(docEnv);
    }
}
