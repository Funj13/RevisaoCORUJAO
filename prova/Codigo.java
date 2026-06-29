
// Codigo do exercicio 2
 
import java.util.Scanner;

public class Codigo {

    public static void main(String[] args) {

    int resultado;

  
    Scanner scan = new Scanner(System.in);    

    System.out.println("====Digite os valores====");

    System.out.println("Digite o valor 1:");
    int d1 = scan.nextInt();

    System.out.println("Digite o valor 2:");
    int d2 = scan.nextInt();

    System.out.println("Digite o valor 3:");
    int d3 = scan.nextInt();

    System.out.println("Digite o valor 4:");
    int d4 = scan.nextInt();

    System.out.println("Digite o valor 5:");
    int d5 = scan.nextInt();

    System.out.println("Digite o valor 6:");
    int d6 = scan.nextInt();

    System.out.println("Digite o valor 7:");
    int d7 = scan.nextInt();

    System.out.println("Digite o valor 8:");
    int d8 = scan.nextInt();

    System.out.println("Digite o valor 9:");
    int d9 = scan.nextInt();

    System.out.println("Digite o valor 0:");
    int d0 = scan.nextInt();

    resultado = ((d1 * 10) + (d2 * 9) + (d3 * 8) + (d4 * 7) + (d5 * 6) + (d6 * 5) + (d7 * 4) + (d8 * 3) + (d9 * 2) + (d0 * 1))/ 11;
 
    if(resultado == 0){
        System.out.println("Resultado:" + resultado + "\n");
        System.out.println("Resultado válido");
    }else{
        System.out.println("Resultado:" + resultado + "\n");
        System.out.println("Resultado invalido.");
    }

    
    }
    
}
