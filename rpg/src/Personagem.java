import java.util.Scanner;

public abstract class Personagem {
    
    //Atributos
    private String nome;
    private int vida, mana, dano, danoEsp;

    //Getters
    public String getNome(){
        return nome;
    }

    public int getVida(){
        return vida;
    }

    public int getMana(){
        return mana;
    }

    public int getDano(){
        return dano;
    }

    public int getDanoEsp(){
        return danoEsp;
    }

    //Setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setVida(int vida){
        this.vida = vida;
    }

    public void setMana(int mana){
        this.mana = mana;
    }

    public void setDano(int dano){
        this.dano = dano;
    }

    public void setDanoEsp(int danoEsp){
        this.danoEsp = danoEsp;
    }

    //Método
    public abstract void lutar(Scanner sc);

    public abstract void defender(Guerreiro alvo);

    public abstract void defender(Mago alvo);

}
