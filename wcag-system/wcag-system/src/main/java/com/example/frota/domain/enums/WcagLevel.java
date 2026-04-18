package com.example.frota.domain.enums;

public enum WcagLevel {

    A("A - Básico"),
    AA("AA - Intermediário"),
    AAA("AAA - Avançado");

    private final String label;

    WcagLevel(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
