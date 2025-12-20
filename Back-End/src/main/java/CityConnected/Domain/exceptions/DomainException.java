package CITYCONNECTED.exceptions;

//    
//* exceção específica do domínio.
//* Regra quebrada = erro de domínio, não erro técnico.
//

public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }
}
