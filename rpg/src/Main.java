import java.util.Scanner;

public class Main{

    public static void main(String[] args){
        //Scanner
        Scanner sc = new Scanner(System.in);

        //Declaração de objetos
        Personagem thor = new Guerreiro("Thor");
        Personagem merlin = new Mago("Merlin");

        //Teste
        while(thor.getVida() > 0 && merlin.getVida() > 0){
            thor.luta(sc, merlin);
            thor.status();
            merlin.status();

            if(merlin.getVida() <= 0){
                break;
            }

            merlin.luta(sc, thor);
            thor.status();
            merlin.status();
        }

        Personagem vencedor = thor.getVida() > 0 ? thor : merlin;
        System.out.println(vencedor.getNome() + " venceu a luta");
    }
}