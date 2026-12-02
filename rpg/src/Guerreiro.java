public class Guerreiro extends Personagem {

    //Método
    public Guerreiro(String nome){
        setNome(nome);
        setVida(150);
        setDano(10);
        setDanoEsp(20);
        setMana(5);
    }

    @Override 
    public void atacar(Personagem alvo){
        System.out.println(this.getNome() + " utiliza sua espada para fazer um corte leve em  " + alvo.getNome());
        alvo.receberDano(this);
    }

    @Override 
    public void atacarEsp(Personagem alvo){
        if(this.getMana() == 0){
            System.out.println("Sua mana acabou seu ataque falhou");
        }else{
            alvo.receberDanoEsp(this);
        }
    }
}