package ATVtesteEstacionamento;

import java.time.LocalDateTime;

public class Caminhao extends Veiculos {

    public Caminhao(String placa, String modelo, LocalDateTime hr_Entrada) {
        super(placa, modelo, hr_Entrada);
        //TODO Auto-generated constructor stub
    }

    @Override
    public double CalcularValor(int horas) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calcularValor'");
    }
    
}
