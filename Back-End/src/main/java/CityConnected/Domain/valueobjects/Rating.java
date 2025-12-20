package CITYCONNECTED.valueobjects;

import CITYCONNECTED.exceptions.DomainException;

// Nota de avaliação (0 a 5).

public class Rating {

    private final double valor;

    public Rating(double valor) {
        if (valor < 0.0 || valor > 5.0) {
            throw new DomainException("Valor de avaliação inválido. Deve estar entre 0.0 e 5.0.");
        }
        this.valor = valor;
    }
    public double getValor() {
        return valor;
    }
}
