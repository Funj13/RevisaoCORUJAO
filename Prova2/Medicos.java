import java.util.ArrayList;
import java.util.Date;

public class Medicos {
    private String nome;
    private String CPF;
    private String endereco;
    private String telefone;
    private int salario;
    private String CRM;
    private Date hr_inicio;
    private Date hr_fim;
    private String especialidade;
    private ArrayList<PlanosdeSaude> planosdeSaude;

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

    public int getSalario(){
        return salario;
    }

    public void setSalario(int salario){
        this.salario = salario;
    }

    public String getCRM(){
        return CRM;
    }

    public void setCRM(String CRM){
        this.CRM = CRM;
    }

    public Date getHR_inicio(){
        return hr_inicio;
    }

    public void setHR_inicio(Date hr_inicio){
        this.hr_inicio = hr_inicio;
    }

    public Date getHR_fim(){
        return hr_fim;
    }

    public void setHR_fim(Date hr_fim){
        this.hr_fim = hr_fim;
    }

    public String getEspecialidade(){
        return especialidade;
    }

    public void setEspecialidade(String especialidade){
        this.especialidade = especialidade;
    }

    public ArrayList<PlanosdeSaude> getPlanosdeSaudes() {
        return this.planosdeSaude;
    }

    public void setPlanodeSaude(ArrayList<PlanosdeSaude> planosdeSaude) {
        this.planosdeSaude = planosdeSaude;
    }


    
}
// (O medico tem q ter o CRM, hr de inicio e fim atendimento, especialidade méd, lista plan saude) 
//Funcionarios = medico ou secretario, nome, CPF, endereco, telefone, salario. 
