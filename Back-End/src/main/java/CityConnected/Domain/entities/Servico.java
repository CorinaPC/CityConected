package CITYCONNECTED.entities;

import java.util.UUID;

//Serviço oferecido (ex: encanamento, eletricista, limpeza).

public class Servico {
    
    private final UUID id;
    private final String nome;
    private final String cartegoria;
    private final String descricao;

    public Servico(String nome, String cartegoria, String descricao) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.cartegoria = cartegoria;
        this.descricao = descricao;
    }
}
