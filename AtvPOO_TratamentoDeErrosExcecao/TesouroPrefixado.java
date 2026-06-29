public class TesouroPrefixado extends Investimento {
    private String nomeTitulo;
    private double taxaJurosAnual;
    private double percentualImpostoRenda;


    
    public TesouroPrefixado(double saldo, Clientes cliente, int numeroMeses, String nomeTitulo, double taxaJurosAnual,double percentualImpostoRenda, FundoInvestimento rendimento) {
            super(saldo, cliente, numeroMeses);
        if (cliente instanceof PessoaFisica){
            this.nomeTitulo = nomeTitulo;
            this.taxaJurosAnual = taxaJurosAnual;
            this.percentualImpostoRenda = percentualImpostoRenda;
        }else{
            throw new IllegalArgumentException("Erro: a pessoa não e fisica");
        }
    }

    public String getNomeTitulo() {
        return nomeTitulo;
    }
    public double getTaxaJurosAnual() {
        return taxaJurosAnual;
    }
    public double getPercentualImpostoRenda() {
        return percentualImpostoRenda;
    }
    public void setNomeTitulo(String nomeTitulo) {
        this.nomeTitulo = nomeTitulo;
    }
    public void setTaxaJurosAnual(double taxaJurosAnual) {
        this.taxaJurosAnual = taxaJurosAnual;
    }
    public void setPercentualImpostoRenda(double percentualImpostoRenda) {
        this.percentualImpostoRenda = percentualImpostoRenda;
    }

    @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        double saldoAtual = getSaldo();
        double impostoDevido = 0.15;

        double taxaJurosMensal = (taxaJurosAnual / 12);

        double saldoBrutoProjetado = ( saldoAtual * Math.pow((1 + taxaJurosMensal), numeroMeses));

        double rendimentoBruto = (saldoBrutoProjetado - saldoAtual);

        double saldoLiquidoProjetado = (saldoAtual + rendimentoBruto - impostoDevido);

        return saldoLiquidoProjetado;
    }

    @Override
    public void simularPassagemDeMes() {
        double saldoAtual = getSaldo();
        double rendimentoDoMes = (this.getSaldo() * ( this.taxaJurosAnual / 12.0));
        setSaldo(saldoAtual+rendimentoDoMes);
    
    }
}
