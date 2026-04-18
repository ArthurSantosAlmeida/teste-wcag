package com.example.frota.domain.enums;

public enum WcagPrinciple {

    PERCEIVABLE("Perceptível"),
    OPERABLE("Operável"),
    UNDERSTANDABLE("Compreensível"),
    ROBUST("Robusto");

    private final String label;

    WcagPrinciple(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
