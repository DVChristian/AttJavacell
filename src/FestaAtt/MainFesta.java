package FestaAtt;

public class MainFesta {
    public static void main(String[] args) {

        Festa festa = new Festa(
                "Erik",
                "Salão de Festas",
                80,
                "Tecnologia",
                3500.00);

        System.out.println(festa.getAniversariante());
        System.out.println(festa.getLocal());
        System.out.println(festa.getConvidados());
        System.out.println(festa.getTema());
        System.out.println(festa.getCusto());
    }
}
