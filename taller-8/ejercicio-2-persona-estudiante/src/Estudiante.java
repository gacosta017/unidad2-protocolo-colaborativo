public class Estudiante extends Persona{
   private String matricula;

   //Sobreescritura del metodo construcctor
    public Estudiante (String nombre, int edad, String matricula){
        super(nombre, edad); //Llamada al constructor de Persona
        this.matricula = matricula;
    }
    //Sobreescribiendo metodo para mostrar informacion completa de Estudiante
    @Override

    public void verInformacion(){
        super.verInformacion();
        System.out.println("Matricula: " + matricula);
    }
}
