package Academia;

import java.util.List;

public class Natacao extends Modalidade{

    public Natacao(String nome, List<Descricao> descricao, String instrutor) {
        super(nome, descricao, instrutor);
    }

    @Override
    public double valorFinalMenAluno() {
       return super.getValorBase() + 50.00;
    }
    
    
}
