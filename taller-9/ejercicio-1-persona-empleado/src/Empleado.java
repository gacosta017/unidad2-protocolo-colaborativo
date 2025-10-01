public class Empleado extends Persona {
    // atributo adicional
    private double salario;

    // constructor que usa super
    public Empleado(String nombre, int edad, double salario) {
        super(nombre, edad); // llama al constructor de Persona
        this.salario = salario;
    }

    // sobrescritura del metodo mostrarDetalles
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // llama al metodo de Persona
        System.out.println("Salario: " + salario);
    }
}