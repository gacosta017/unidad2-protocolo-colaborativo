public class Principal {
    public static void main(String[] args) {
        //Crear un vehiculo
        Vehiculo vehiculo = new Vehiculo("Toyota", 180);
        vehiculo.mostrarInformacion();

        System.out.println("-------------------------");

        //crear un coche
        Coche coche = new Coche("Mazda", 220, 4);
        coche.mostrarInformacion();
    }
}
