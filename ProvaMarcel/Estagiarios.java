public class Estagiarios extends Funcionario {
    private int meses;

    public Estagiarios(String nome, int matricula, double salarioFixo, int meses) {
        super(nome, matricula, salarioFixo);
        this.meses = meses;
    }

    public int getMeses() {
        return meses;
    }

    public void setMeses(int meses) {
        this.meses = meses;
    }

    @Override
    public double bonusSalarial() {
        double salarioFixo = getSalarioFixo();
        double bonus = 0.0;
        if (meses <= 24) {
            bonus = salarioFixo * ( 0.1 * meses);
            return bonus;
        }else{
            bonus = (salarioFixo * 0.24);
            return bonus;
        }
    }

    @Override
    public double descontosSalarial() {
        return 0;
    }

    
    
}
