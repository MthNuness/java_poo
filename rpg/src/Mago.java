public class Mago extends Player {

    //Métodos
    public Mago(String nome){
        setNome(nome);
        setVida(75);
        setDano(5);
        setDanoEsp(25);
        setMana(12);
    }

    @Override
    public void atacar(Guerreiro alvo){
        System.out.println("O " + this.getNome() + " puxa seu cajado e bate ele na nuca do " + alvo.getNome());

        alvo.receberDano(null);
    }

    @Override
    public void atacarEsp(Guerreiro alvo){
        System.out.println("O " + this.getNome() + " puxa seu cajado e começa a conjurar uma enorme bola de fogo semelhante ao sol, ele prepara ela calmamente até que ele atira sobre o corpo de " + alvo.getNome());

        alvo.receberDanoEsp(null);
    }


































































    public void receberDano(Guerreiro alvo){
        if (getVida() > 0 ){
            setVida(getVida() - alvo.getDano());
        }else{
            System.out.println(getNome() + " já esta morto");
        }

        if(getVida() < 0){
            setVida(0);
        }
    }

    public void receberDanoEsp(Guerreiro alvo){
        if (getVida() > 0 ){
            setVida(getVida() - alvo.getDanoEsp());
        }else{
            System.out.println(getNome() + " já esta morto");
        }

        if(getVida() < 0){
            setVida(0);
        }
    }
    
}
