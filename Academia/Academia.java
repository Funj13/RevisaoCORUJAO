package Academia;

import java.util.ArrayList;
import java.util.List;

public class Academia extends AlunosMatriculados {

    private String nome;
    private String endereco;
    private List<AlunosMatriculados> alunosM;

    public Academia(String nome, List<Descricao> descricao, String instrutor, String nome2, String endereco, List<AlunosMatriculados> alunosM) {
        super(nome, descricao, instrutor);
        nome = nome2;
        this.endereco = endereco;
        this.alunosM = alunosM;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<AlunosMatriculados> getAlunosM() {
        return alunosM;
    }

    public void setAlunosM(List<AlunosMatriculados> alunosM) {
        this.alunosM = alunosM;
    }

    public double calcularTotalMensalAluno(Alunos aluno) throws IllegalAccessException{
        double total = 0;
        for (AlunosMatriculados alunosMatriculados : alunosM) {
            if(alunosMatriculados.getAluno().getCpf().equals(aluno.getCpf())){
                total += alunosMatriculados.getModalidade().valorFinalMenAluno();
            }
        }
        return total;
    }

}
