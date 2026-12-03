package com.medeirosdev.carteira_api.enums;

public enum TransactionType {

    DEPOSIT ("Depósito"),
    WITHDRAW ("Saque");

    private String description;

    TransactionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
