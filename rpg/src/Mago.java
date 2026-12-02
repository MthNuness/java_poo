import java.util.Scanner;

public class Mago extends Personagem{

    //Métodos
    @Override
    public void lutar(Scanner sc){
        System.out.println("========================================");
        System.out.println("      SEU OPONENTE É UM GUERREIRO       ");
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
    }

    public void atacar(Guerreiro alvo){

    }

    @Override
    public void defender(){

    }

    @Override
    public void receberDano(){

    }

    public void feitico(){

    }
}
