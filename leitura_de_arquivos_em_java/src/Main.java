import java.io.BufferedReader;
import java.io.FileReader;

public class Main{
    
    public static void main(String[] args){

        String caminhoArquivo = 
        "C:/Users/mthln/Documentos/Programação/java_poo/leitura_de_arquivos_em_java/src/usuario.txt";

        BufferedReader leitor = null;

        try{
            //Todo Código de leitura
            FileReader leitorArquivo = new FileReader(caminhoArquivo);
            leitor = new BufferedReader(leitorArquivo);

            String linha = leitor.readLine(); //Ler a primeira linha
            System.out.println(linha); 

            linha = leitor.readLine(); //Ler a segunda linha
            System.out.println(linha); 

            linha = leitor.readLine(); //Ler a terceira linha
            System.out.println(linha); 


        }catch(Exception erro){
            System.out.println("Deu ruim");
            System.out.println(erro.getMessage());
        }
    }
}



