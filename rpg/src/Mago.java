public class Mago extends Personagem {

    //Métodos
    public Mago(String nome){
        super(nome, 75, 10, 5, 30, 4);
    }

    @Override 
    public void atacar(Personagem alvo){
        if(getVida() > 0){
            System.out.println(this.getNome() + " utiliza seu cajado como porrete e disfere um ataque contra " + alvo.getNome());
            alvo.receberDano(this);
        }else{
            System.out.println("Aceite a derrota e vá até o além");
        }
    }

    @Override 
    public void atacarEsp(Personagem alvo){
        if(this.getVida() > 0){
            if(this.getMana() == 0){
                System.out.println("Sua mana acabou seu ataque falhou");
            }else{
                System.out.println(this.getNome() + " começa a soltar chamas pelo seu cajado, lentamente vai se formando uma enorme bola de fogo, cada vez mais é possível ver a semelhança dela com o sol até que ela sai voando na direção de " + alvo.getNome());
                alvo.receberDanoEsp(this);
                this.setMana(getMana() - 1);
            }
        }else{
            System.out.println("Aceite a derrota e vá até o além");
        }
    }
}
