package PetShop;

import java.util.ArrayList;
import java.util.List;

public class PetShop {
    private String nome;
    private List<Animal> listaAnimais;

    public PetShop(String nome) {
        this.nome = nome;
        this.listaAnimais = new ArrayList<Animal>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Animal> getListaAnimais() {
        return listaAnimais;
    }

    public void setListaAnimais(ArrayList<Animal> listaAnimais) {
        this.listaAnimais = listaAnimais;
    }

    public void adicionarAnimal(Animal animal){
        this.listaAnimais.add(animal);
    }

    public void removerAnimal(Animal animal){
        this.listaAnimais.remove(animal);
    }

    public double faturamentoTotal(){
        double total = 0;
        for (Animal animal : listaAnimais) {
            total += animal.calcularServico();
            System.out.println("Passou pelo for do faturamento");
        }
        return total;
    }
    
}
