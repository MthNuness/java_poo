import java.util.Scanner;

public class Main{

    public static void main(String[] args){
        //Scanner
        Scanner sc = new Scanner(System.in);

        //Declaração de objetos
        Personagem thor = new Guerreiro("Thor");
        Personagem merlin = new Mago("Merlin");

        //Teste
        for(; merlin.getVida() > 0 && thor.getVida() > 0;){

            thor.luta(sc, merlin);
            merlin.status();
            merlin.luta(sc, thor);
            thor.status();
        }
    }
}