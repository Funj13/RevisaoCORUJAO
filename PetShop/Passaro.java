package PetShop;

public class Passaro extends Animal{

    public Passaro(String nome, String raca, Double peso) {
        super(nome, raca, peso);
        //TODO Auto-generated constructor stub
    }

    @Override
    public double calcularServico() {
        return 25.00;
    }
    
    
}
