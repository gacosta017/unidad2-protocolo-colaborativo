/*Ejercicio 3: Clase Empleado y Clase Gerente
1. Define una clase Empleado con atributos nombre y salario y un método mostrarDetalles que muestre ambos atributos.
2. Crea una clase Gerente que herede de Empleado y agregue un atributo departamento.
3. Define un método en Gerente que sobrescriba el método mostrarDetalles de Empleado para mostrar también el departamento.
4. Crea una clase de prueba para instanciar objetos de Empleado y Gerente, y utiliza sus métodos. */

public class Empleado {
    protected String nombre;
    protected double salario;

    public Empleado (String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    } 
    public void mostrarDetalles(){
        System.out.println("El nombre es: " + nombre + 
        "\nSU salario es: " + salario);
    }

}
