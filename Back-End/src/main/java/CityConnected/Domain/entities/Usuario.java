package CITYCONNECTED.entities;

import CITYCONNECTED.enums.TipoUsuario;
import CITYCONNECTED.valueobjects.Email;

import java.util.UUID;

//* Entidade Usuário
//* Identificada por UUID.
//* Possui nome, email, senha (hash) e tipo (morador/prestador).
//

public class Usuario {
    
    private final UUID id;
    private final String nome;
    private final Email email;
    private final String senhaHash;
    private final TipoUsuario tipo;

    public Usuario(String nome, Email email, String senhaHash, TipoUsuario tipoUsuario) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
        this.tipo = tipoUsuario;
    }

    public UUID getId() {
        return id;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }
}

// Usuário não muda de tipo de tipo no dominio. Mudança de papel é caso de uso, não setter.
