public class Main{

    public static void main(String [] args){
        Cachorro c1 = new Cachorro(11.3, 7, 4, "Marrom");

        System.out.println("Ele tem " + c1.getPeso() + " Kg" );
        System.out.println(c1.getIdade() + " Anos");
        System.out.println(c1.getMembros() + " Patas");
        System.out.println("Ele tem o pelo " + c1.getPelo());

        c1.locomover();
        c1.emitirSom();
        c1.abanarRabo();
        c1.alimentar();

        System.out.println("");
        System.out.println("===========================================");
        System.out.println("");

        Canguro c2 = new Canguro(50.5, 14, 4, "Caramelo");

        System.out.println("Ele tem " + c1.getPeso() + " Kg" );
        System.out.println(c1.getIdade() + " Anos");
        System.out.println(c1.getMembros() + " Patas");
        System.out.println("Ele tem o pelo " + c1.getPelo());

        c2.locomover();
        c2.emitirSom();
        c2.usarBolsa();
        c2.alimentar();

        System.out.println("");
        System.out.println("===========================================");
        System.out.println("");

        Tartaruga t1 = new Tartaruga(34.7, 43, 4, "Verdes");

        System.out.println("Ele tem " + t1.getPeso() + " Kg" );
        System.out.println(t1.getIdade() + " Anos");
        System.out.println(t1.getMembros() + " Patas");
        System.out.println("Ele tem o pelo " + t1.getEscamas());

        t1.locomover();
        t1.emitirSom();
        t1.alimentar();




    }
}
