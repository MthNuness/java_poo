public class Main{

    public static void main(String[] args){
        Double valor = 1000.0;
        Double entrada = 100.0;
        Integer parcela = 10;

        try{
            Financeiro f = new Financeiro(valor, entrada, parcela);
            System.out.println(f.Parcela());
        }

        catch(RuntimeException e){
             System.out.println(e.getMessage());
        }

    }
}















