package com.medeirosdev.carteira_api.enums;

public enum Role {

    USER ("Usuário comum"),
    ADMIN ("Administrador");

    private String description;

    Role(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
