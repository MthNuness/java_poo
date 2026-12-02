import java.util.Scanner;

public interface Menu {
    
    void atacar(Personagem alvo);
    void atacarEsp(Personagem alvo);
    void receberDano(Personagem atacante);
    void receberDanoEsp(Personagem atacante);
    void curar();
    void status();
    void luta(Scanner sc, Personagem alvo);
}
