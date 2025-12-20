package CITYCONNECTED.entities;

import CITYCONNECTED.enums.StatusAtendimento;
import CITYCONNECTED.exceptions.DomainException;

import java.util.UUID;  

// Atendimento é onde a regra de negócio acontece.
// Representa a interação entre cliente e prestador.   

public class Atendimento {
    
    private final UUID id;
    private final Usuario cliente;
    private final Prestador prestador;
    private final Servico servico;
    private final Bairro bairro;
    private StatusAtendimento status;

    public Atendimento(Usuario cliente, Prestador prestador, Servico servico, Bairro bairro) {
        this.id = UUID.randomUUID();
        this.cliente = cliente;
        this.prestador = prestador;
        this.servico = servico;
        this.bairro = bairro;
        this.status = StatusAtendimento.PENDENTE;
    }

    public void iniciar () {
        this.status = StatusAtendimento.EM_ANDAMENTO;
    }

    public void concluir () {
        if (status != StatusAtendimento.EM_ANDAMENTO) {
            throw new DomainException("Atendimento deve estar em andamento para ser concluído.");
        }
        this.status = StatusAtendimento.CONCLUIDO;
    }

    public StatusAtendimento getStatus() {
        return status;
    }
}
