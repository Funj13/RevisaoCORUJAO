public class FundoInvestimento extends Investimento {
    private String nomeFundo;
    private String cnpjGestora;
    private double taxaAdministracaoAnual;
    private double rendimento;    

    public FundoInvestimento(double saldo, Clientes cliente, int numeroMeses, String nomeFundo, String cnpjGestora,
            double taxaAdministracaoAnual, double rendimento) {
        super(saldo, cliente, numeroMeses);
        this.nomeFundo = nomeFundo;
        this.cnpjGestora = cnpjGestora;
        this.taxaAdministracaoAnual = taxaAdministracaoAnual;
        this.rendimento = rendimento;
    }

    public String getNomeFundo() {
        return nomeFundo;
    }

    public void setNomeFundo(String nomeFundo) {
        this.nomeFundo = nomeFundo;
    }

    public String getCnpjGestora() {
        return cnpjGestora;
    }

    public void setCnpjGestora(String cnpjGestora) {
        this.cnpjGestora = cnpjGestora;
    }

    public double getTaxaAdministracaoAnual() {
        return taxaAdministracaoAnual;
    }

    public void setTaxaAdministracaoAnual(double taxaAdministracaoAnual) {
        this.taxaAdministracaoAnual = taxaAdministracaoAnual;
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento;
    }
    
        @Override
    public double calcularSaldoProjetado(int numeroMeses) {
        double rendimentoMensalBruto = 0.01;
        double taxaDeAdministracaoMensal = ( taxaAdministracaoAnual / 12);
        double saldoProjetadoMes = 0.0;
            for(FundoInvestimento i : taxaDeAdministracaoMensal){
                double saldoProjetadoMesAnterior = getSaldo();
                double saldoProjetado = saldoProjetadoMesAnterior * (1 + rendimentoMensalBruto);
                double taxaAdmDoMesProjetado = saldoProjetadoMesAnterior * taxaDeAdministracaoMensal;
                saldoProjetadoMes = taxaAdmDoMesProjetado;
            }
            return saldoProjetadoMes;
        return 0;
    }

    @Override
    public void simularPassagemDeMes() {
        double rendimentoBrutoMensal = 0;
     //apareceu chamado no serviço :c n deu pra terminar.   
    }
}
