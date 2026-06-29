import java.util.ArrayList;

public class Clinica{
    private String nome;
    private String endereco;
    private String numRegistro;
    private String CNPJ;
    private ArrayList<Funcionarios> funcionarios;

    public Clinica(String nome, String endereco, String numRegistro, String CNPJ) {
        this.nome = nome;
        this.endereco = endereco;
        this.numRegistro = numRegistro;
        this.CNPJ = CNPJ;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return this.endereco;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
    public String getNumRegistro() {
        return this.numRegistro;
    }
    public void setNumRegistro(String numRegistro){
        this.numRegistro = numRegistro;
    }
    public String getCNPJ(){
        return this.CNPJ;
    }
    public void setCNPJ(String CNPJ){
        this.CNPJ = CNPJ;
    }
    

}


// Clinica = nome, endereco, numRegistro, CNPJ, funcionarios

//Especialidade = nome, numero de registro, 
//Plano de saude = nome, telefone, CNPJ, endereco.


//secretario =
