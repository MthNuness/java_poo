import java.util.Scanner;

public class Guerreiro extends Personagem{

    //Métodos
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

    public void escolha(int valor, Mago alvo){
        switch(valor){
            case 1:
                atacar(alvo);
                break;
            case 2:
                ataqueEsp();
                break;
            case 3:
                defender();
        }
    }

    public void atacar(Mago alvo){
        
    }

    @Override 
    public void defender(){

    }

    @Override
    public void receberDano(){

    }

    public void ataqueEsp(){

    }
}
