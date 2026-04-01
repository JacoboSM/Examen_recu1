package org;

public class FraudeException extends RuntimeException {
    public FraudeException() {
        super("¡Aviso a la guardia civil! intento de doble voto detectado");
    }
}
