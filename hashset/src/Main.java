import java.util.HashSet;
import java.util.Set;

public class Main{

    public static void main(String[] args){

        //Declarando objetos
        Usuario objt1 = new Usuario("João");
        Usuario objt2 = new Usuario("Matheus");
        Usuario objt3 = new Usuario("Nunes");
        Usuario objt4 = new Usuario("Clara");
    
        //Declarando Set
        Set<Usuario> nomesU = new HashSet<>();
        Set<String> nomes = new HashSet<>();

        //Adicionando
        nomesU.add(objt1);      nomes.add("João");
        nomesU.add(objt2);      nomes.add("Matheus");
        nomesU.add(objt3);      nomes.add("Nunes");
        nomesU.add(objt4);      nomes.add("Clara");

        System.out.println(nomesU);
        System.out.println(nomes);

        //Removendo
        nomesU.remove(objt1);   nomes.remove("João");

        System.out.println(nomesU);
        System.out.println(nomes);

    }
}