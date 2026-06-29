public class PlanosdeSaude {
    private String nomePlano;
    private String tipoPlano;

    public PlanosdeSaude(String nomePlano, String tipoPlano){
        this.nomePlano = nomePlano;
        this.tipoPlano = tipoPlano;

    }

    public String getNomePlano(){
        return this.nomePlano;
    }

    public void setNomePlano(String nomePlano){
        this.nomePlano = nomePlano;
    }

    public String getTipoPlano(){
        return this.tipoPlano;
    }

    public void setTipoPlano(String tipoPlano){
        this.tipoPlano = tipoPlano;
    }
}
