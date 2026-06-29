public abstract class Investimento {
    private double saldo;
    private Clientes cliente;
    private int numeroMeses;
    
    

    public Investimento(double saldo, Clientes cliente, int numeroMeses) {
        this.saldo = saldo;
        this.cliente = cliente;
        this.numeroMeses = numeroMeses;
    }
 
    public double getSaldo() {
        return saldo;
    }
    public double setSaldo(double saldo) {
        return this.saldo = saldo;
    }
    public Clientes getCliente() {
        return cliente;
    }

    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }

    public boolean aplicarValor(double valor){
        if(valor > 0){
            this.saldo += valor;
            return true;
        }
        return false;
    }
    public boolean resgatarValor(double valor){
        if (valor <= this.saldo) {
            this.saldo = this.saldo - valor;
            return true;
        }
        return false;
    }
    public abstract double calcularSaldoProjetado(int numeroMeses);

    public abstract void simularPassagemDeMes();

    public void setNumeroMeses(int numeroMeses) {
        this.numeroMeses = numeroMeses;
    }
    public int getNumeroMeses() {
        return numeroMeses;
    }
}
