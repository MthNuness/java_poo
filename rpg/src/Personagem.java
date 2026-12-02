import java.util.Scanner;

public abstract class Personagem {
    
    //Atributos
    private String nome;
    private int vida, mana, dano, danoEsp, pocoes;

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

    public int getPocoes(){
        return pocoes;
    }

    //Setters
    public void setNome(String nome){
        this.nome = nome;
    }

    public void setVida(int vida){
        this.vida = Math.max(vida, 0);
    }

    public void setMana(int mana){
        this.mana = Math.max(mana, 0);
    }

    public void setDano(int dano){
        this.dano = dano;
    }

    public void setDanoEsp(int danoEsp){
        this.danoEsp = danoEsp;
    }

    public void setPocoes(int pocoes){
        this.pocoes = Math.max(pocoes, 0);
    }

    //Método
    public Personagem(String nome, int vida, int mana, int dano, int danoEsp, int pocoes){
        setNome(nome);
        setVida(vida);
        setMana(mana);
        setDano(dano);
        setDanoEsp(danoEsp);
        setPocoes(pocoes);
    }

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

    public void curar(){
        if(this.getVida() > 0 && this.getPocoes() > 0){
            System.out.println(this.getNome() + " puxa uma de suas poções de cura e consegue se recuperar");
            this.vida += 15;
            this.setPocoes(getPocoes() - 1);
        }else if(this.getPocoes() < 0){
            System.out.println("Suas poções acabaram");
        }else{
            System.out.println("Você está morto");
        }
    }

    public void status(){
        System.out.println("");
        System.out.println("======================================");
        System.out.println("                STATUS                ");
        System.out.println("======================================");
        System.out.println("");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Vida: " + this.getVida());
        System.out.println("Mana: " + this.getMana());
        System.out.println("");
    }

    public void luta(Scanner sc, Personagem alvo){
        System.out.println("");
        System.out.println("======================================");
        System.out.println("                 LUTA                 ");
        System.out.println("======================================");
        System.out.println("");
        System.out.println("[ 1 ] GOLPE");
        System.out.println("[ 2 ] ATAQUE ESPECIAL");
        System.out.println("[ 3 ] CURAR");
        System.out.println("");
        System.out.print("FAÇA A SUA ESCOLHA:");
        int valor = sc.nextInt();
        switch(valor){
            case 1:
                this.atacar(alvo);
                break;
            case 2:
                this.atacarEsp(alvo);
                break;
            case 3:
                this.curar();
                break;
            default:
            System.out.println("Opção inválida, você perdeu a vez!");
        }
    }
}
