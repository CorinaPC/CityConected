package CITYCONNECTED.valueobjects;

import CITYCONNECTED.exceptions.DomainException;

//
//* Value Object: representa um email.
//* não tem identidade, só valor.
//
public class Email {

    private String endereco;
    public Email(String endereco) {
        if (endereco == null || !endereco.contains("@")) {
            throw new DomainException("Endereço de email inválido.");
        }
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }
}