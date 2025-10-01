public class Principal {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Adriana", 40);
        Estudiante estudiante1 = new Estudiante("Gerson", 38, "7502420017");

        System.out.println("Los datos de persona son:");
        persona1.verInformacion();

        System.out.println("Los datos de estudiante son:");
        estudiante1.verInformacion();


    }
}
