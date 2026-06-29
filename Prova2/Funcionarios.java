import java.util.ArrayList;

public class Funcionarios {
    private ArrayList<Medicos> medico;
    private ArrayList<Secretarios> secretario;

    public Funcionarios(ArrayList<Medicos> medicos, ArrayList<Secretarios> secretario) {
        this.medico = medicos;
        this.secretario = secretario;
    }
    public ArrayList<Medicos> getMedico(){
        return this.medico;
    }

    public void setMedicos(ArrayList<Medicos> medico){
        this.medico = medico;
    }

    public ArrayList<Secretarios> getSecretario(){
        return this.secretario;
    }

    public void setSecretario(ArrayList<Secretarios> secretario){
        this.secretario = secretario;
    }

    
    
}
