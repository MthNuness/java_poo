public class Mamiferos extends Animais {
    
    //Atributos
    protected String pelo;

    //Getters e Setters

    public String getPelo(){
        return pelo;
    }

    public void setPelo(String pelo){
        this.pelo = pelo;
    }

    //Métodos
    public Mamiferos(double peso, int idade, int membros, String pelo){
        setPeso(peso);
        setIdade(idade);
        setMembros(membros);
        setPelo(pelo);
    }

    public void locomover(){
        System.out.println("Correndo");
    }

    public void alimentar(){
        System.out.println("Mamando");
    }

    public void emitirsom(){
        System.out.println("Sons de Mamiferos");
    }
}
