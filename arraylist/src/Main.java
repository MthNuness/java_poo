import java.util.ArrayList;
import java.util.List;

public class Main {
    
    public static void main(String[] args){
        
        //Declaração de objetos
        Usuario obj1 = new Usuario("Oliver");
        Usuario obj2 = new Usuario("Matheus");
        Usuario obj3 = new Usuario("João");
        Usuario obj4 = new Usuario("Maria");

        //Criando uma ArrayList
        List<Usuario> listaDeObjetos = new ArrayList<>();
        List<Integer> numeros = new ArrayList<>();

        //Utilizando ArrayList

        //Adicionando
        listaDeObjetos.add(obj1); numeros.add(10);
        listaDeObjetos.add(obj2); numeros.add(11);
        listaDeObjetos.add(obj3); numeros.add(15);
        listaDeObjetos.add(obj4); numeros.add(10);
        
        //Tamanho
        int quant = listaDeObjetos.size();
        int quant1 = numeros.size();
        System.out.println(quant);
        System.out.println(quant1);

        //Recuperar ou acessar
        Usuario primeiro = listaDeObjetos.get(0);         int numero1 = numeros.get(0);
        Usuario quarto = listaDeObjetos.get(quant - 1);   int ultimoNumero = numeros.get(quant - 1);

        System.out.println(primeiro.getNome());           System.out.println(numero1);
        System.out.println(quarto.getNome());             System.out.println(ultimoNumero);

        //Remover
        Usuario terceiro = listaDeObjetos.get(3);         int numero3 = numeros.get(3);
        listaDeObjetos.remove(terceiro);                  numeros.remove(3);
        System.out.println(terceiro.getNome());           System.out.println(numero3);
        
        




    }
}
