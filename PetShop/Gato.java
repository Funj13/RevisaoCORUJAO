package PetShop;

public class Gato extends Animal{

    public Gato(String nome, String raca, Double peso) {
        super(nome, raca, peso);
        //TODO Auto-generated constructor stub
    }

    @Override
    public double calcularServico() {
        return 60.00;
    }
    

    
}
