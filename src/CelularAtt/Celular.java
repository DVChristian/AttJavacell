package CelularAtt;

public class Celular {

    private String marca;
    private String modelo;
    private String cor;
    private int armazenamento;
    private String modeloCamera;

    public Celular(String marca, String modelo, String cor, int armazenamento, String modeloCamera) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.armazenamento = armazenamento;
       this.modeloCamera = modeloCamera;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public String getModeloCamera() {

        return modeloCamera;
    }

    public void setModeloCamera(String modeloCamera) {
        this.modeloCamera = modeloCamera;
    }
}