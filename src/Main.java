public class Main {
    public static void main(String[] args) {

        Perro perro = new Perro("Kiltro","Milly",90);
        Gato gato = new Gato(false,"Pame",20);

        perro.mostrarInfo();
        perro.hacerSonido();

        System.out.println();

        gato.mostrarInfo();
        gato.hacerSonido();

    }
}