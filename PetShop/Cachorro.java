package PetShop;

public class Cachorro extends Animal{

    public Cachorro(String nome, String raca, Double peso) {
        super(nome, raca, peso);
       
    }

    @Override
    public double calcularServico() {
        return 10.00 * super.getPeso();
    }
    
    
}
