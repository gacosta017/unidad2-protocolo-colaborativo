public class SubClase extends ClaseBaseA/*, ClaseBaseB */{

    //sobreescritura de metodo de CaseBaseA
    @Override
    public void infoClaseA() {
        super.infoClaseA();
        System.out.println("Metodo sobreescrito de Subclase");
    }

/* @Override
    public void infoClaseB();
        super.infoClaseB()
        System.out.println("Metodo sobreescrito de Subclase");
 */
    public void verDatoDeClaseA(){
       // System.out.println(datoDeClaseA);
       super.verDatoDeClaseA();
       System.out.println("Este es un mensaje desde la SubClase");
    }

}
