public class Usuario {

    //Atributos
    String nome;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public Usuario(String nome){
        setNome(nome);
    }
}
