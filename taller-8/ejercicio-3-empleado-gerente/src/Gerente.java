public class Gerente extends Empleado {
    // Atributo adicional
    private String departamento;

    // Constructor sobreescrito
    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario); // Llamada al constructor de Empleado
        this.departamento = departamento;
    }

    // Sobrescritura del metodo mostrarDetalles
    @Override
    public void mostrarDetalles() {
        System.out.println("Gerente: " + nombre + "\nSalario: $" + salario + "\nDepartamento: " + departamento);
    }
}