import java.util.Scanner;

public class Player extends Personagem{

    //Métodos
    @Override 
    public void lutar(Scanner sc){
        System.out.println("========================================");
        System.out.println("         SEU OPONENTE É UM MAGO         ");
        System.out.println("========================================");
        System.out.println("");
        System.out.println("");
        System.out.println("[ 1 ] Golpe com arma");
        System.out.println("[ 2 ] Ataque especial");
        System.out.println("[ 3 ] Defender");
        System.out.println("");
        System.out.println("TOME SUA DECISÃO: ");
        int valor = sc.nextInt();
    }

    public  void defender(){

    }

    public  void receberDano(){

    }
    
}
