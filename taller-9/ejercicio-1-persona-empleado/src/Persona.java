/*Ejercicio 1: Clase Persona y Clase Empleado
1. Define una clase Persona con los atributos nombre y edad, y un método mostrarDetalles.
2. Define una clase Empleado que herede de Persona y agregue un atributo departamento.
3. En la clase Empleado, sobrescribe el método mostrarDetalles para mostrar también el departamento utilizando super. */
public class Persona {
    // atributos principales
    protected String nombre;
    protected int edad;

    // constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // metodo para mostrar detalles
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre + "\nEdad: " + edad);
    }
}