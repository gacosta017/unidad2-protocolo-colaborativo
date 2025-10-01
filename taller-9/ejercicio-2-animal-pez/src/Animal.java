/*Ejercicio 2: Clase Animal y Clase Pez
1. Define una clase Animal con un atributo especie y un método mostrarEspecie.
2. Define una clase Pez que herede de Animal y agregue un atributo tipoDeAgua.
3. Utiliza super para invocar el constructor y el método de la clase base desde Pez. */

public class Animal {
    // atributos
    protected String nombre;

    // constructor
    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // metodo para mostrar informacion
    public void mostrarInformacion() {
        System.out.println("Nombre del animal: " + nombre);
    }
}