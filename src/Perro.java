public class Perro extends Mascota {

    private String raza;

    public Perro(String raza, String nombre, int edad) {

        super(nombre, edad);

        this.raza = raza;

    }

    public void hacerSonido(){

        System.out.println("Guauu!!!!!");

    }

    public void mostrarInfo(){

        super.mostrarInfo();

        System.out.println("Raza: " + raza);

    }
}
