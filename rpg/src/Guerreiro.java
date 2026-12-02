public class Guerreiro extends Personagem {

    //Método
    public Guerreiro(String nome){
        super(nome, 150, 5, 10, 20, 2);
    }

    @Override 
    public void atacar(Personagem alvo){
        if(getVida() > 0){
            System.out.println(this.getNome() + " utiliza sua espada para fazer um corte leve em  " + alvo.getNome());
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
                System.out.println(this.getNome() + " puxa sua espada com mais força do que o normal, a água ao redor começa a evaporar quando chamas negras aparecem em sua espada, lentamente ele carrega essas chamas e despara um corte profundo em " + alvo.getNome());
                alvo.receberDanoEsp(this);
                this.setMana(getMana() - 1);
            }
        }else{
            System.out.println("Aceite a derrota e vá até o além");
        }
    }
}