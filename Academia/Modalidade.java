package Academia;

import java.util.List;

public abstract class Modalidade{

    private String nome;
    private List<Descricao> descricao;
    private String instrutor;
    private Double valorBase;
    

    public Modalidade(String nome, List<Descricao> descricao, String instrutor) {
        this.nome = nome;
        this.descricao = descricao;
        this.instrutor = instrutor;
        this.valorBase = 80.00;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Descricao> getDescricao() {
        return descricao;
    }

    public void setDescricao(List<Descricao> descricao) {
        this.descricao = descricao;
    }

    public String getInstrutor() {
        return instrutor;
    }

    public void setInstrutor(String instrutor) {
        this.instrutor = instrutor;
    }

    public Double getValorBase() {
        return valorBase;
    }

    public void setValorBase(Double valorBase) {
        this.valorBase = valorBase;
    }

    public abstract double valorFinalMenAluno();

    


    
}