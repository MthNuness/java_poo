public class Cachorro extends Mamiferos {

    //Métodos
    public Cachorro(double peso, int idade, int membros, String pelo){
        super(peso, idade, membros, pelo);
    }

    @Override 
    public void emitirSom(){
        System.out.println("Latindo");
    }

    public void enterrarOsso(){
        System.out.println("Enterrando osso na terra");
    }

    public void abanarRabo(){
        System.out.println("Abanando o rabo");
    }
    
}
