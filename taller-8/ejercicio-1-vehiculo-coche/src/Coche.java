public class Coche extends Vehiculo {
    // Atributo propio de la clase Coche
    private int numeroDePuertas;

    // Constructor
    public Coche(String marca, int velocidadMaxima, int numeroDePuertas) {
        super(marca, velocidadMaxima); // Llama al constructor de Vehiculo
        this.numeroDePuertas = numeroDePuertas;
    }

    // Metodo para mostrar informacion del coche
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Usa el metodo de la clase padre
        System.out.println("Número de puertas: " + numeroDePuertas);
    }
}