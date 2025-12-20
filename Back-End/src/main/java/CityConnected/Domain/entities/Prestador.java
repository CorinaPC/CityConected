package CITYCONNECTED.entities;

import CITYCONNECTED.valueobjects.Rating;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

//Prestador é um aggregate
//Centraliz a serviços, bairros atendidos e rating

public class Prestador {
    
    private final UUID id;
    private final Usuario usuario;
    private final List<Servico> servicos;
    private final List<Bairro> bairrosAtendidos;
    private  Rating rating;

    public Prestador(Usuario usuario) {
        this.id = UUID.randomUUID();
        this.usuario = usuario;
        this.servicos = new ArrayList<>();
        this.bairrosAtendidos = new ArrayList<>();
        this.rating = new Rating(0.0, 0);
    }

    public void atualizarRating(Rating novoRating) {
        this.rating = novoRating;
    }
}
