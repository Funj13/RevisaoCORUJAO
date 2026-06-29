package ATVtesteEstacionamento;

import java.util.ArrayList;

public class Estacionamento {
    private String nome;
    private ArrayList<Veiculos> veiculos;

    public Estacionamento(String nome) {
        this.nome = nome;
        this.veiculos = new ArrayList<Veiculos>();
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public ArrayList<Veiculos> getVeiculos() {
        return veiculos;
    }
    public void setVeiculos(ArrayList<Veiculos> veiculos) {
        this.veiculos = veiculos;
    }



}
