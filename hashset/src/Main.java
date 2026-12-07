import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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
        System.out.println(objt1.getNome());
        System.out.println(nomes);

        //Removendo
        nomesU.remove(objt1);   nomes.remove("João");

        System.out.println(nomesU);
        System.out.println(nomes);

        //Tamanho
        System.out.println(nomesU.size());
        System.out.println(nomes.size());

        //Se possue
        System.out.println(nomesU.contains(objt1));
        System.out.println(nomes.contains("Matheus"));

        //Limpando
        nomes.clear();      nomesU.clear();

        System.out.println(nomesU);
        System.out.println(nomes);

        //Passando uma List para um Set
        List<Integer> numerosList = new ArrayList<>();

        numerosList.add(1);
        numerosList.add(2);
        numerosList.add(3);
        numerosList.add(3);
        numerosList.add(2);
        numerosList.add(1);
        
        System.out.println(numerosList);

        Set<Integer> numerosSet = new HashSet<>();
        numerosSet.addAll(numerosList);
        System.out.println(numerosSet);



    }
}