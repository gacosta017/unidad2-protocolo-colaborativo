public class Principal {
    public static void main(String[] args) {
        // crear objeto de la clase Animal
        Animal animal1 = new Animal("Tortuga");
        animal1.mostrarInformacion();

        System.out.println("-----**********-----");

        //crear objeto de la clase Pez
        Pez pez1 = new Pez("Delfin", "Agua salada");
        pez1.mostrarInformacion();
    }
}
