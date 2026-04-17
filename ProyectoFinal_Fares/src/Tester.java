public class Tester extends Empleado {

    /**
     * Atributo adicional: manual o automatizado
     */
    private String tipoTesting;

    /**
     * Constructor
     *
     * @param nombre
     * @param legajo
     * @param salarioBase
     * @param tipoTesting
     */

    public Tester(String nombre, int legajo, double salarioBase, String tipoTesting)
            throws SalarioInvalidoException {
        super(nombre, legajo, salarioBase);
        this.tipoTesting = tipoTesting;
    }

    /**
     * Método Get sirve para obtener el atributo tipo de testing.
     *
     * @return
     */

    public String getTipoTesting() {
        return tipoTesting;
    }

    /**
     * Método Set sirve para establecer o modificar el valor del atributo tipoTesting.
     *
     * @param tipoTesting
     */

    public void setTipoTesting(String tipoTesting) {
        this.tipoTesting = tipoTesting;
    }

    /**
     * Métodos 1) trabajar, que retorna el tipo de testing realizado por el testes,
     * y 2) calcular salario, que retorna el salario base más la bonificación
     * para los diferentes tipos de testing (Automatizado y manual).
     *
     * @return
     */


    @Override
    public double calcularSalario() {
        if (tipoTesting != null && tipoTesting.equalsIgnoreCase("Automatizado")) {
            return getSalarioBase() * 1.25; // +25%
        }
        // Por defecto lo tratamos como Manual (o cualquier otro valor)
        return getSalarioBase() * 1.15; // +15%
    }


    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo de Testing: " + tipoTesting);
    }


    @Override
    public String trabajar() {
        // Aquí defines qué hace el tester al trabajar
        System.out.println("El tester " + getNombre() +
                " está realizando pruebas de tipo: " + tipoTesting);
        return "Testing " + tipoTesting;
    }

}
