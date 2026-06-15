package FestaAtt;

public abstract class FestaAniversario {

    private String aniversariante;
    private String local;
    private int convidados;
    private String tema;
    private double custo;

    public FestaAniversario(String aniversariante, String local,
                            int convidados, String tema, double custo) {
        this.aniversariante = aniversariante;
        this.local = local;
        this.convidados = convidados;
        this.tema = tema;
        this.custo = custo;
    }

    public String getAniversariante() {
        return aniversariante;
    }

    public void setAniversariante(String aniversariante) {
        this.aniversariante = aniversariante;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public int getConvidados() {
        return convidados;
    }

    public void setConvidados(int convidados) {
        this.convidados = convidados;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }
}
