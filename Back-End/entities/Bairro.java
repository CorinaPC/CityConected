package CITYCONNECTED.entities;

import java.util.UUID;
public class Bairro {
    
    private final UUID id;
    private final String nome;

    public Bairro(String nome) {
        this.id = UUID.randomUUID();
        this.nome = nome;
    }
}