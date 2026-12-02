public class Guerreiro extends Player {

    //Método
    public Guerreiro(String nome){
        setNome(nome);
        setVida(150);
        setDano(10);
        setDanoEsp(20);
        setMana(5);
    }

    @Override 
    public void atacar(Mago alvo){
        System.out.println("O " + this.getNome() + " puxa sua espada e realiza um ataque contra o " + alvo.getNome());

        alvo.receberDano(null);
    }

    @Override 
    public void atacarEsp(Mago alvo){
        System.out.println("O " + this.getNome() + " puxa sua espada ela emiti um feixo de chamas negras que perfuram e queimam " + alvo.getNome());

        alvo.receberDanoEsp(null);
    }











































    
    public void receberDano(Mago alvo){
        if (getVida() > 0 ){
            setVida(getVida() - alvo.getDano());
        }else{
            System.out.println(getNome() + " já esta morto");
        }

        if(getVida() < 0){
            setVida(0);
        }
    }

    public void receberDanoEsp(Mago alvo){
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
