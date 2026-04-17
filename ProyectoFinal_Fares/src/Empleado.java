public abstract class Empleado implements Trabajador {

    /**
     * Atributos privados
     */

    private String nombre;
    private int legajo;
    private double salarioBase;


    /**
     * Constantes para validacion
     */

     private static final double SALARIO_MINIMO=0;
     private static final double SALARIO_MÁXIMO=1000000;



    /**
     * Métodos:
     * Constructor que inicializa los siguientes atributos relacionados a cada trabajador.
     *
     * @param nombre
     * @param legajo
     * @param salarioBase
     */

    public Empleado(String nombre, int legajo, double salarioBase) throws SalarioInvalidoException {
        this.nombre = nombre;
        this.legajo = legajo;
        setSalarioBase(salarioBase);
    }

    /**
     * Métodos Getters y Setters para todos los atributos. Esto se llama "Encapsulamiento".
     */

    public String getNombre() {
        return nombre;
    }

    public int getLegajo() {
        return legajo;
    }

    public double getSalarioBase() {
        return salarioBase;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public void setSalarioBase(double salarioBase) throws SalarioInvalidoException {
        if (salarioBase < 0) {
            throw new SalarioInvalidoException
                    ("Error: el salario base no puede ser menor a 0. Valor recibido: " + salarioBase);
        }

        if (salarioBase > 1_000_000) {
            throw new SalarioInvalidoException("Error: el salario base no puede ser mayor a 1,000,000. Valor recibido: " + salarioBase);
        }
        this.salarioBase = salarioBase;
    }


    /**
     * Métodos para mostrar información que imprima los datos del empleado:
     */

    public void mostrarInformacion() {
        System.out.println("---Información del Empleado---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Legajo: " + legajo);
        System.out.println("Actividad: " + trabajar());
        System.out.println("SalarioBase: $ " + salarioBase);
    }


    /**
     *
     * @return Aquí estamos sobreescribiendo el método calcular salario.
     * No se esta programando nada aquí todavía ya que el método es abstract, pero
     * ya que este método reemplaza al de la interfaz, las clases hijas se encargarán
     * de darle cuerpo.
     */

    @Override
    public abstract double calcularSalario();



@Override
public abstract String trabajar();
}







