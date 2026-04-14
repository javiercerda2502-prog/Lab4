public class Gato extends Mascota {

    private boolean esDeInterior;

    public Gato(boolean esDeInterior, String nombre, int edad) {

        super(nombre, edad);

        this.esDeInterior = esDeInterior;

    }

    public void hacerSonido() {

        System.out.println("Miau!!!!!");

    }

    public void mostrarInfo(){

        super.mostrarInfo();

        System.out.println("Es de interior? " + (esDeInterior ? "yes" : "no"));

    }

}
