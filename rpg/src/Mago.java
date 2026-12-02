public class Mago extends Personagem {

    //Métodos
    public Mago(String nome){
        setNome(nome);
        setVida(75);
        setDano(5);
        setDanoEsp(25);
        setMana(12);
    }

    public void atacar(Personagem alvo){
        System.out.println(this.getNome() + " utiliza seu cajado como porrete e disfere um ataque contra " + alvo.getNome());
        alvo.receberDano(this);
    }

    public void atacarEsp(Personagem alvo){
        if(this.getMana() == 0){
            System.out.println("Sua mana acabou seu ataque falhou");
        }else{
            alvo.receberDanoEsp(this);
        }
    }
}
