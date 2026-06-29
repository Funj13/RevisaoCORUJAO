package ATVtesteEstacionamento;



public abstract class Veiculos {
    private String placa;
    private String modelo;
    private int hr_Entrada;
    
    public Veiculos(String placa, String modelo, int hr_Entrada) {
        this.placa = placa;
        this.modelo = modelo;
        this.hr_Entrada = hr_Entrada;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getHr_Entrada() {
        return hr_Entrada;
    }

    public void setHr_Entrada(int hr_Entrada) {
        this.hr_Entrada = hr_Entrada;
    }

    public abstract int CalcularValor(int horas);  

}
