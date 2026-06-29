package Academia;
import java.util.List;

public class AlunosMatriculados extends Modalidade{

    private Alunos aluno;
    private Modalidade modalidade;
    
    public Alunos getAluno(){ return aluno;}
    public Modalidade getModalidade(){ return modalidade;}

    public AlunosMatriculados(String nome, List<Descricao> descricao, String instrutor) {
        super(nome, descricao, instrutor);
    }


    @Override
    public double valorFinalMenAluno() {
        return 0;
    }

    
    
}
