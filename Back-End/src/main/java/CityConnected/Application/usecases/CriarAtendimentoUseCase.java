package main.java.CityConnected.Application.usecases;

import CITYCONNECTED.entities.*;

// Orquestra a criação de um novo atendimento.
// Não contém lógica de negócio, apenas coordena a criação.

public class CriarAtendimentoUseCase {
    
    public Atendimento executar (
        Usuario cliente,
        Prestador prestador,
        Servico servico,
        Bairro bairro
    ) {
        return new Atendimento(cliente, prestador, servico, bairro);
    }
}
