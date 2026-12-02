public class Guerreiro extends Player {

    //Método
    public Guerreiro(String nome){
        setNome(nome);
        setVida(150);
        setDano(10);
        setDanoEsp(20);
        setMana(5);
    }









    public void atacar(Mago alvo){
        System.out.println("O " + this.getNome() + " puxa sua espada e realiza um ataque contra o " + alvo.getNome());
        
        if (alvo.getVida() >= 0){
            alvo.setVida(getVida() - 10);
        }
    }
    
}
