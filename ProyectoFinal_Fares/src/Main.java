
public class Main {

    public static void main(String[] args) {

        try {
            // 1) Crear al menos un objeto de cada tipo
            Desarrollador dev = new Desarrollador("Ana", 101, 200000, "Java");
            Tester tester = new Tester("Luis", 202, 180000, "Automatizado");
            Gerente gerente = new Gerente("Marta", 303, 250000, 6);

            // 2) Polimorfismo: array de tipo Trabajador
            Trabajador[] trabajadores = { dev, tester, gerente };

            // 3) Recorrer array e invocar métodos
            System.out.println("===== RECORRIENDO TRABAJADORES (POLIMORFISMO) =====");
            for (Trabajador t : trabajadores) {
                System.out.println("\nActividad: " + t.trabajar());
                System.out.println("Salario calculado: " + t.calcularSalario());
                System.out.println();

                // 5) Mostrar información del empleado
                if (t instanceof Empleado) {
                    ((Empleado) t).mostrarInformacion();
                }
            }

            // 4) Demostrar manejo de excepción (salario inválido)
            System.out.println("\n===== DEMOSTRACIÓN DE EXCEPCIÓN =====");
            Desarrollador devInvalido = new Desarrollador("Pedro", 404, -50, "Python");
            // Esta línea no se ejecutará porque lanza excepción en el constructor
            System.out.println(devInvalido.calcularSalario());

        } catch (SalarioInvalidoException e) {
            System.out.println("Se capturó SalarioInvalidoException: " + e.getMessage());
        }
    }
}
