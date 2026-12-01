public abstract class Animais{

    //Atributos
    protected double peso;
    protected int idade;
    protected int membros;

    //Getters
    public double getPeso(){
        return peso;
    } 

    public int getIdade(){
        return idade;
    }

    public int getMembros(){
        return membros;
    }

    //Setters

    public void setPeso(double peso){
        this.peso = peso;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }

    public void setMembros(int membros){
        this.membros = membros;
    }

    //Métodos
    public abstract void locomover();

    public abstract void alimentar();

    public abstract void emitirsom();
}