/*Ejercicio 2: Clase Persona y Clase Estudiante (continuación)
1. Crea una clase Persona con los atributos nombre y edad.
2. Define una clase Estudiante que herede de Persona y agregue un atributo matricula.
3. Define un método en Estudiante que sobrescriba un método en Persona para mostrar los detalles del estudiante incluyendo el nombre, la edad
y la matrícula.
4. Crea una clase de prueba donde instancies objetos de Estudiante y utilices sus métodos. */

public class Persona {

    protected String nombre;
    protected int edad;

    //Constructro parametrizado
    public Persona (String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    // Metodo para mostrar informacion 
    public void verInformacion(){
        System.out.println("Nombre: " + nombre + "\nEdad: " + edad);
    }

}
