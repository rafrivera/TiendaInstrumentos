package duoc.cl.tiendainstrumentos.exception;

public class InstrumentoInvalidoException extends RuntimeException {
    public InstrumentoInvalidoException(String message) {
        super(message);
    }

    public InstrumentoInvalidoException(String message, Throwable causa) {
        super(message, causa);
    }
}
