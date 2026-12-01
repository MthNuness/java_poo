public class Tartaruga extends Repteis {
    
    //Métodos 
    public Tartaruga(double peso, int idade, int membros, String escamas){
        super(peso, idade , membros, escamas);
    }

    @Override 
    public void locomover(){
        System.out.println("Caminhando bem devagar");
    }
}
