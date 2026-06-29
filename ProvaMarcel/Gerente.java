public class Gerente extends Funcionario {
    private double atividadeGerencia;

    public Gerente(String nome, int matricula, double salarioFixo, double atividadeGerencia) {
        super(nome, matricula, salarioFixo);
        this.atividadeGerencia = atividadeGerencia;
    }

    public double getAtividadeGerencia() {
        return atividadeGerencia;
    }

    public void setAtividadeGerencia(double atividadeGerencia) {
        this.atividadeGerencia = atividadeGerencia;
    }

    @Override
    public double bonusSalarial() {
        double salarioFixo = getSalarioFixo();
        double bonus = (salarioFixo * 0.2) + atividadeGerencia;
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
