package PetShop;


public class Main {
    public static void main(String[] args) {
        

        PetShop p = new PetShop("PetCIA");
        Animal a = new Cachorro("Fuzil","Pinsher", 2.00);
        Animal pas = new Passaro("Louro", "Papagaio", 0.5);
        Animal g = new Gato("Bartolomeu","Laranja", 1.00);

        p.adicionarAnimal(a);
        p.adicionarAnimal(pas);
        p.adicionarAnimal(g);

        System.out.println("===============================================");

        System.out.println(p.getNome());
        System.out.println(a.getNome() );
        System.out.println(pas.getNome());
        System.out.println(g.getNome());

        System.out.println("===============================================");

        System.out.println(p.faturamentoTotal());

    }
}
