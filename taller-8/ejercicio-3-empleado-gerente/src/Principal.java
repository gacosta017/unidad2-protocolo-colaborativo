public class Principal {
        public static void main(String[] args) {

        // Crear un empleado
        
        Empleado emp = new Empleado("Ariana", 2500);
        emp.mostrarDetalles();

        System.out.println("---------**********---------");

        // Crear un gerente
        Gerente ger = new Gerente("Isabell", 5000, "Recursos Humanos");
        ger.mostrarDetalles();
    }
}
