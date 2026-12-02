import java.util.Scanner;

public class Player extends Personagem{

    //Métodos
    @Override 
    public void lutar(Scanner sc){
        System.out.println("========================================");
        System.out.println("             UMA LUTA COMEÇA            ");
        System.out.println("========================================");
        System.out.println("");
        System.out.println("");
        System.out.println("[ 1 ] GOLPE COM ARMA");
        System.out.println("[ 2 ] ATAQUE ESPECIAL");
        System.out.println("[ 3 ] DEFENDER");
        System.out.println("");
        System.out.println("TOME SUA DECISÃO: ");
        int valor = sc.nextInt();
        
    }

    public void atacar(Guerreiro alvo){}

    public void atacarEsp(Guerreiro alvo){}

    public void atacar(Mago alvo){}

    public void atacarEsp(Mago alvo){}

    public void defender(Mago Alvo){}

    public void defender(Guerreiro alvo){}
    
}
