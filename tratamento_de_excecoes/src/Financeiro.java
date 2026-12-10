public class Financeiro {

    //Atributos
    public Double valorTotal;
    public double entrada;
    public Integer parcela; 

    //Métodos
    public Financeiro(Double valorTotal, Double entrada, Integer parcela){ 
        if(entrada < valorTotal * 0.2){
            throw new RuntimeException("A entrada tem que ser pelo menos 20% do valor total");
        }else if(parcela < 6){
            throw new RuntimeException("O número mínimo de parcelas é 6");
        }

        this.valorTotal = valorTotal;
        this.entrada = entrada;
        this.parcela = parcela;
    }

    public Double Parcela(){
        return((valorTotal - entrada) / parcela);
    }
    
}
