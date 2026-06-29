import java.util.Date;

public class Pacientes {
    private String nome;
    private String CPF;
    private String endereco;
    private String telefone;
    private Date dt_nasc;
    private String profissao;
    
    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf(){
        return this.CPF;
    }

    public void setCPF(String CPF){
        this.CPF = CPF;
    }

    public String getEndereco(){
        return this.endereco;
    }

    public void setEndereco(String endereco){
        this.endereco = endereco;
    }

    public String getTelefone(){
        return telefone;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }

    public Date getDT_nasc(){
        return dt_nasc;
    }

    public void setDT_nasc(Date dt_nasc){
        this.dt_nasc = dt_nasc;
    }

    public String getProfissao(){
        return profissao;
    }

    public void setProfissao(String profissao){
        this.profissao = profissao;
    }

}
//Pacientes = nome, CPF, endereco, telefone, dt-nasc, profissao