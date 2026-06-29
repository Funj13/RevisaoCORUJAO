package PetShop;

public abstract class Animal {
    private String nome;
    private String raca;
    private Double peso;
    
    public Animal(String nome, String raca, Double peso) {
        this.nome = nome;
        this.raca = raca;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public abstract double calcularServico();
}
