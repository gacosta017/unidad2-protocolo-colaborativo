public class Pez extends Animal {
    // atributo adicional
    private String tipoAgua;

    // constructor que usa super
    public Pez(String nombre, String tipoAgua) {
        super(nombre); // inicializa el atributo heredado
        this.tipoAgua = tipoAgua;
    }

    // sobrescritura del metodo mostrarInformacion
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // llama al metodo de Animal
        System.out.println("Tipo de agua: " + tipoAgua);
    }
}