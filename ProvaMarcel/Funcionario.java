public abstract class Funcionario {
    private String nome;
    private int matricula;
    private double salarioFixo;

    public Funcionario(String nome, int matricula, double salarioFixo) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioFixo = salarioFixo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public double getSalarioFixo() {
        return salarioFixo;
    }

    public void setSalarioFixo(double salarioFixo) {
        this.salarioFixo = salarioFixo;
    }

    public abstract double bonusSalarial();

    public abstract double descontosSalarial();
}
