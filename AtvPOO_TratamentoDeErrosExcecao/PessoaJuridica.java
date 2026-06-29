public class PessoaJuridica extends Clientes {
    private String cnpj;
    private String identificador = "juridica";

    public PessoaJuridica(String nome, String email, String cnpj, String identificador) {
        super(nome, email);
        this.cnpj = cnpj;
        this.identificador = identificador;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
    @Override
    public String getIdentificadorDocumento() {
        return identificador;
    }
    
}
