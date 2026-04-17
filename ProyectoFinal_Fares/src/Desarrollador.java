public class Desarrollador extends Empleado {

    /**
     * Atributo privado:
     */
    private String lenguajePrincipal;

    /**
     * Método Constructor que recibe los parámetros que se deben pasar al método Super, que conecta
     * con la clase padre, Trabajador.
     * @param nombre (String)
     * @param legajo (int)
     * @param salarioBase (double)
     * @param lenguajePrincipal (String)
     */
    public Desarrollador(String nombre,int legajo, double salarioBase, String lenguajePrincipal)
         throws SalarioInvalidoException {
        super(nombre, legajo, salarioBase);
        this.lenguajePrincipal=lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }


    /**
     * Métodos 1) trabajar que retorna el lenguaje principal, y 2) calculaSalario que retorma el salario
     * base más un 30% de bonificación.
     * @return
     */
    @Override
    public String trabajar() {
        return "Desarrollando software en " + lenguajePrincipal;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() * 1.30; //+30%
    }



    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Lenguaje Principal: " + lenguajePrincipal);
    }

}

