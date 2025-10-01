public class Principal {
        public static void main(String[] args) {

        // Crear un empleado
        
        Empleado empleado1 = new Empleado("Ariana", 2500);
        empleado1.mostrarDetalles();

        System.out.println("---------**********---------");

        // Crear un gerente
        Gerente gerente1 = new Gerente("Isabell", 5000, "Recursos Humanos");
        gerente1.mostrarDetalles();
    }
}
