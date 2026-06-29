public class Engenheiro extends Funcionario{
    private int projetosDesenvolvidos;

    public Engenheiro(String nome, int matricula, double salarioFixo, int projetosDesenvolvidos) {
        super(nome, matricula, salarioFixo);
        this.projetosDesenvolvidos = projetosDesenvolvidos;
    }

    public int getProjetosDesenvolvidos() {
        return projetosDesenvolvidos;
    }

    public void setProjetosDesenvolvidos(int projetosDesenvolvidos) {
        this.projetosDesenvolvidos = projetosDesenvolvidos;
    }

    @Override
    public double bonusSalarial() {
        double salarioFixo = getSalarioFixo();
        double bonus =  (salarioFixo * 0.2) + (1000 * projetosDesenvolvidos);
        return bonus;
    }
    
    @Override
    public double descontosSalarial() {
        double salarioFixo = getSalarioFixo();
        double descontoINSS = (salarioFixo * 0.11);
        double descontoFGTS = (salarioFixo * 0.8);
        double descontoTotal = salarioFixo - descontoINSS - descontoFGTS;
        return descontoTotal;
    }
}
