public class PessoaFisica extends Clientes{
    private String cpf;
    private String identificador = "fisica";
    
    public PessoaFisica(String nome, String email, String cpf, String identificador) {
        super(nome, email);
        this.cpf = cpf;
        this.identificador = identificador;
    }

    @Override
    public String getIdentificadorDocumento() {

        return identificador;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    
}
