public class Main{

    public static void main(String[] args){
        Personagem G = new Guerreiro("Thor");
        Personagem M = new Mago("Merlin");

        G.atacar(M);
        M.atacar(G);
    }
}