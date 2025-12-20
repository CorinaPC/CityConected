package CITYCONNECTED.valueobjects;

import CITYCONNECTED.exceptions.DomainException;

public class CPf {

    private final String numero;

    public CPf(String numero) {
        if (numero == null || !numero.matches("\\d{11}")) {
            throw new DomainException("Número de CPF inválido.");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }
}
