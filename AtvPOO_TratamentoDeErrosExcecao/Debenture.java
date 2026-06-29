public class Debenture extends Investimento {
    private String nomeEmpresaEmissora;
    private double taxaJurosAnualDebenture;
    private double percentualTributacaoPJ;

    public Debenture(double saldo, Clientes cliente, int numeroMeses, String nomeEmpresaEmissora,
            double taxaJurosAnualDebenture, double percentualTributacaoPJ) {
        super(saldo, cliente, numeroMeses);
        this.nomeEmpresaEmissora = nomeEmpresaEmissora;
        this.taxaJurosAnualDebenture = taxaJurosAnualDebenture;
        this.percentualTributacaoPJ = percentualTributacaoPJ;
    }
    public String getNomeEmpresaEmissora() {
        return nomeEmpresaEmissora;
    }
    public void setNomeEmpresaEmissora(String nomeEmpresaEmissora) {
        this.nomeEmpresaEmissora = nomeEmpresaEmissora;
    }
    public double getTaxaJurosAnualDebenture() {
        return taxaJurosAnualDebenture;
    }
    public void setTaxaJurosAnualDebenture(double taxaJurosAnualDebenture) {
        this.taxaJurosAnualDebenture = taxaJurosAnualDebenture;
    }
    public double getPercentualTributacaoPJ() {
        return percentualTributacaoPJ;
    }
    public void setPercentualTributacaoPJ(double percentualTributacaoPJ) {
        this.percentualTributacaoPJ = percentualTributacaoPJ;
    }

        @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        
        return 0;
    }

    @Override
    public void simularPassagemDeMes() {

        
    }
}
