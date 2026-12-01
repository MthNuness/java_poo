public class Repteis extends Animais {
    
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
    public Repteis(double peso, int idade, int membros, String Escamas){
        setPeso(peso);
        setIdade(idade);
        setMembros(membros);
        setEscamas(Escamas);
    }
    

    public void locomover(){
        System.out.println("Rastejando");
    }

    public void alimentar(){
        System.out.println("Comendo Vegetais");
    }

    public void emitirsom(){
        System.out.println("Sons de Répteis");
    }
}
