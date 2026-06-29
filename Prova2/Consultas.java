import java.util.ArrayList;
import java.util.Date;

public class Consultas {
    private ArrayList<Pacientes> pacientes;
    private ArrayList<Medicos> medicos;
    private ArrayList<Secretarios> secretarios;
    private Date dt_hora_consulta;
    private ArrayList<PlanosdeSaude> planosdeSaudes;
    private int valor;
    private String informacoes;

    public Consultas(ArrayList<Pacientes> pacientes, ArrayList<Medicos> medicos, ArrayList<Secretarios> secretarios, Date dt_hora_consulta, ArrayList<PlanosdeSaude> planosdeSaudes) {
        this.pacientes = pacientes;
        this.medicos = medicos;
        this.secretarios = secretarios;
        this.dt_hora_consulta = dt_hora_consulta;
        this.planosdeSaudes = planosdeSaudes;
    }
    public int getValor() {
        return this.valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public String getInformacoes(){
        return this.informacoes;
    }
    
    public void setInformacoes(String informacoes){
        this.informacoes = informacoes;
    }

    public Date getDT_hora_consulta(){
        return this.dt_hora_consulta;
    }

    public void setDT_hora_consulta(Date dt_hora_consulta){
        this.dt_hora_consulta = dt_hora_consulta;
    }

    public ArrayList<PlanosdeSaude> getPlanosdeSaudes() {
        return this.planosdeSaudes;
    }

    public void setPlanodeSaude(ArrayList<PlanosdeSaude> planosdeSaudes) {
        this.planosdeSaudes = planosdeSaudes;
    }


    

}
//Consultas = pacientes, médico, secretario, dt-hora, plano utilizado, valor, informações-extra, 