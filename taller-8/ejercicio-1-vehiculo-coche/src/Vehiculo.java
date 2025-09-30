/*Ejercicio 1: Clase Vehiculo y Clase Coche
1. Define una clase Vehiculo con los atributos marca y velocidadMaxima.
2. Define una clase Coche que herede de Vehiculo y agregue un atributo numeroDePuertas.
3. Define métodos para mostrar la información del vehículo y del coche. */

public class Vehiculo {

    // Atributos
    protected String marca;
    protected int velocidadMaxima;

    // Constructor
    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Metodo para mostrar informacion del vehiculo
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + "\nVelocidad máxima: " + velocidadMaxima + " km/h");
    }
}