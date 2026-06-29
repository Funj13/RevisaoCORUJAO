public class Main{

    public static void main(String[] args) {
        RH rh = null;
        Funcionario e1 = new Engenheiro("eviadaoo", 7765, 8698, 8);
        Funcionario g1 = new Gerente("nome", 12, 1234, 12);
        Funcionario en1 = new Estagiarios("null", 0, 1222, 5);
        System.out.println(e1.bonusSalarial());
        System.out.println(g1.bonusSalarial());
        System.out.println(en1.bonusSalarial());
        System.out.println(e1.descontosSalarial());
        System.out.println(g1.descontosSalarial());
        System.out.println(rh);

    }
    
}
