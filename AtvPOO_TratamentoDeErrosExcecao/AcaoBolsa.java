public class AcaoBolsa extends Investimento{
    private String codigoAcao;
    private String nomeEmpresa;
    private double taxaCorretagemFixaMensal;
    private double valorizacaoMensalMedia = 0.008;
    
    public AcaoBolsa(double saldo, Clientes cliente, int numeroMeses, String codigoAcao, String nomeEmpresa,
            double taxaCorretagemFixaMensal) {
        super(saldo, cliente, numeroMeses);
        this.codigoAcao = "PETR4";
        this.nomeEmpresa = "Petrobras PN";
        this.taxaCorretagemFixaMensal = 10.0;
    }
    public String getCodigoAcao() {
        return codigoAcao;
    }
    public String getNomeEmpresa() {
        return nomeEmpresa;
    }
    public double getTaxaCorretagemFixaMensal() {
        return taxaCorretagemFixaMensal;
    }
    public void setCodigoAcao(String codigoAcao) {
        this.codigoAcao = codigoAcao;
    }
    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }
    public void setTaxaCorretagemFixaMensal(double taxaCorretagemFixaMensal) {
        this.taxaCorretagemFixaMensal = taxaCorretagemFixaMensal;
    }

        @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        double saldoAtual = getSaldo();

        double saldoBrutoProjetado = (saldoAtual * Math.pow((1 + valorizacaoMensalMedia), numeroMeses));

        double taxaCorretagemPerido = (taxaCorretagemFixaMensal * numeroMeses);

        double total = saldoBrutoProjetado - taxaCorretagemPerido;
        if (total >= 0) {
            return total;
        }
        return 0;
    }

    @Override
    public void simularPassagemDeMes() {
        double valorizacao = 0;
        valorizacao = (this.setSaldo(this.getSaldo() * (1 + valorizacaoMensalMedia)));

        if (valorizacao - taxaCorretagemFixaMensal >= 0) {
            setSaldo(valorizacao);
            
        }
        


    }
}
