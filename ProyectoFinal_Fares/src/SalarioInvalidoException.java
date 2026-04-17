/**
 * Excepcion personalizada para validar salario invalido.
 * Extiende de Exception.
 */

public class SalarioInvalidoException extends Exception {

    /**
     * Constructor que recibe un mensaje de error.
     * @param message descripcion del error de validacion.
     */
    public SalarioInvalidoException(String message) {
        super(message);
    }
}

