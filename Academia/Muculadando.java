package Academia;

import java.util.List;

public class Muculadando extends Modalidade {

    public Muculadando(String nome, List<Descricao> descricao, String instrutor) {
        super(nome, descricao, instrutor);
    }

    @Override
    public double valorFinalMenAluno() {
        return super.getValorBase();
    }
    
}
