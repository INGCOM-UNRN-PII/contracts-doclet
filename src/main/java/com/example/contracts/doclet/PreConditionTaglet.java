package com.example.contracts.doclet;

import jdk.javadoc.doclet.Taglet;
import java.util.Map;

public class PreConditionTaglet extends ContractTaglet {
    public PreConditionTaglet() {
        super("pre", "Precondiciones");
    }
}
