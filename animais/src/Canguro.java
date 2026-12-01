public class Canguro extends Mamiferos {

    //Métodos
    public Canguro(double peso, int idade, int membros, String pelo){
        super(peso, idade, membros, pelo);
    }

    public void usarBolsa(){
        System.out.println("Guardando o filho");
    }

    @Override 
    public void locomover(){
        System.out.println("Pulando");
    }
}
