public class Ave extends Animais {
    
    //Atributos
    protected String pena;

    //Getters e Setters
    public String getPena(){
        return pena;
    }

    public void setPena(String pena){
        this.pena = pena;
    } 

    //Métodos
    public Ave(double peso, int idade, int membros, String Pena){
        setPeso(peso);
        setIdade(idade);
        setMembros(membros);
        setPena (Pena);
    }
    
    public void locomover(){
        System.out.println("Voando");
    }

    public void alimentar(){
        System.out.println("Comendo Sementes");
    }

    public void emitirsom(){
        System.out.println("Barulhos de aves");
    }

    public void fazerNinho(){
        System.out.println("Construindo ninho");
    }
}