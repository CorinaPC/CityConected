package CITYCONNECTED.entities;

import CITYCONNECTED.enums.StatusAtendimento;
import CITYCONNECTED.exceptions.DomainException;
import CITYCONNECTED.valueobjects.Rating;

// Avaliação só nasce a partir de um atendimento concluído.

public class Avaliacao {

    private final UUID id;
    private final Atendimento atendimento;
    private final Rating nota;
    private final String comentario;

    public Avaliacao(Rating nota, String comentario, Atendimento atendimento) {
        if (atendimento.getStatus() != StatusAtendimento.CONCLUIDO) {
            throw new DomainException("Avaliação só pode ser feita para atendimentos concluídos.");
        }
        
        this.id = UUID.randomUUID();
        this.nota = nota;
        this.comentario = comentario;
        this.atendimento = atendimento;
    }

}