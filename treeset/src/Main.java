import java.util.TreeSet;

public class Main{

    public static void main(String[] args){
        
        TreeSet<Integer> arvoreBinaria = new TreeSet<>();

        //Adicionando
        arvoreBinaria.add(4);       arvoreBinaria.add(3);
        arvoreBinaria.add(2);       arvoreBinaria.add(5);
        arvoreBinaria.add(6);       arvoreBinaria.add(7);
        arvoreBinaria.add(1);
        
        System.out.println(arvoreBinaria);

        //Pegando o primeiro e o utlimo
        int primeiro = arvoreBinaria.first();
        int ultimo = arvoreBinaria.last();

        System.out.println(primeiro);
        System.out.println(ultimo);

        //Removendo
        arvoreBinaria.remove(6);
        System.out.println("Removendo o elemento 6 " + arvoreBinaria.remove(6));

        //Conferindo se contém
        System.out.println("O elemento 6 contém na árvore " + arvoreBinaria.contains(6));
    }

}