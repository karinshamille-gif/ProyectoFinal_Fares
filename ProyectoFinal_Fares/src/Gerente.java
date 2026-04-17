public class Gerente extends Empleado {
    /**
     * Atributo adicional
     */
    private int empleadosACargo;

    /**
     * Constructor
     */

    public Gerente(String nombre, int legajo,double salarioBase,int empleadosACargo)
            throws SalarioInvalidoException {
        super(nombre, legajo, salarioBase);
        this.empleadosACargo = empleadosACargo;
    }

    /**
     * Método Get sirve para obtener cantidad
     * de empleados a cargo.
     * @return
     */

    public int getEmpleadosACargo() {

        return empleadosACargo;
    }

    /**
     * Método Set sirve para asignar o cambiar el valor de
     * empleados a cargo, es decir, la cantidad de empleados
     * @param empleadosACargo
     */

    public void setEmpleadosACargo(int empleadosACargo) {
        this.empleadosACargo = empleadosACargo;
    }

    /**
     * Método "trabajar" retorna la cantidad de empleados a cargo del gerente.
     * @return
     */

    @Override
    public String trabajar() {

        return "Gestionando equipo de " + empleadosACargo + " empleados";
    }

    /**
     * Método "calcularSalario retorna el salario base más $5000 por cada empleado a cargo.
      * @return
     */

    @Override
    public double calcularSalario() {

        return getSalarioBase() + (5000 * empleadosACargo);
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Empleados a cargo: " + empleadosACargo);
    }

}
