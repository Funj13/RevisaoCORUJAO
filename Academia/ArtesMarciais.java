package Academia;

import java.util.List;

public class ArtesMarciais extends Modalidade{

    public ArtesMarciais(String nome, List<Descricao> descricao, String instrutor) {
        super(nome, descricao, instrutor);
    }

    @Override
    public double valorFinalMenAluno() {
        return super.getValorBase() + 30.00;
    }  
}
