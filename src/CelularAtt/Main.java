package CelularAtt;

public class Main {
    public static void main(String[] args) {

        Celular celular = new Celular(
                "Samsung",
                "Galaxy S24",
                "Preto",
                256,
                "Principal(Wide), Ultra Grande Angular (Ultrawide)");

        System.out.println(celular.getMarca());
        System.out.println(celular.getModelo());
        System.out.println(celular.getCor());
        System.out.println(celular.getArmazenamento());
        System.out.println(celular.getModeloCamera());
    }
}