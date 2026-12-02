import java.util.Scanner;

public abstract class Personagem {
    
    //Atributos
    private String nome;
    private int vida, nivel, mana, dano;

    //Getters
    public String getNome(){
        return nome;
    }

    public int getVida(){
        return vida;
    }

    public int getNivel(){
        return nivel;
    }

    public int getMana(){
        return mana;
    }

    public int getDano(){
        return dano;
    }

    //Setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setVida(int vida){
        this.vida = vida;
    }

    public void setNivel(int nivel){
        this.nivel = nivel;
    }

    public void setMana(int mana){
        this.mana = mana;
    }

    public void setDano(int dano){
        this.dano = dano;
    }

    //Método
    public abstract void lutar(Scanner sc);

    public abstract void defender();

    public abstract void receberDano();
}
