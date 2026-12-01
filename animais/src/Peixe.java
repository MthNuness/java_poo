public class Peixe extends Animais {
    
    //Atributos
    protected String escamas;

    //Getters e Setters
    public String getEscamas(){
        return escamas;
    }

    public void setEscamas(String escamas){
        this.escamas = escamas;
    } 

    //Métodos
    public Peixe(double peso, int idade, int membros, String Escamas){
        setPeso(peso);
        setIdade(idade);
        setMembros(membros);
        setEscamas(Escamas);
    }
    
    public void locomover(){
        System.out.println("Nadando");
    }

    public void alimentar(){
        System.out.println("Comendo algas");
    }

    public void emitirsom(){
        System.out.println("Peixe não faz som");
    }

    public void soltarBolha(){
        System.out.println("Soltando bolhas");
    }
}
