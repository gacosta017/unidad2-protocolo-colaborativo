public class Principal {
        public static void main(String[] args) {
        // crear objeto de la clase Persona
        Persona persona1 = new Persona("Carlos", 30);
        persona1.mostrarDetalles();

        System.out.println("----------*******----------");

        // crear objeto de la clase Empleado
        Empleado empleado1 = new Empleado("Laura", 28, 3500.0);
        empleado1.mostrarDetalles();
    }
}
