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

        if(this.getVida() <= 0){
            setVida(0);
        }
    }

    public void setMana(int mana){
        this.mana = mana;
        if(this.mana <= 0){
            setMana(0);
        }
    }

    public void setDano(int dano){
        this.dano = dano;
    }

    public void setDanoEsp(int danoEsp){
        this.danoEsp = danoEsp;
    }

    //Método
    public abstract void atacar(Personagem alvo);

    public abstract void atacarEsp(Personagem alvo);

    public void receberDano(Personagem atacante){
        if(this.getVida() <= 0){
            System.out.println(this.getNome() + " já está morto");
        }else {
            this.setVida(getVida() - atacante.getDano());
        }
    }

    public void receberDanoEsp(Personagem atacante){
        if(this.getVida() <= 0){
            System.out.println(this.getNome() + " já está morto");
        }else {
            this.setVida(getVida() - atacante.getDanoEsp());
        }
    }
}
