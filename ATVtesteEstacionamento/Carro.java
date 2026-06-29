package ATVtesteEstacionamento;


public class Carro extends Veiculos {

    public Carro(String placa, String modelo, int hr_Entrada) {
        super(placa, modelo, hr_Entrada);
    }

    @Override
    public int CalcularValor(int horas) {
        //private LocalDateTime hr_Saida = LocalDateTime.now();

        int tarifa = 5 * (super.getHr_Entrada() - horas);
        return tarifa;
    }
    
     
}
