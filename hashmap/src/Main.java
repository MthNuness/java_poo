import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {

        //Declarando
        HashMap <String, Integer> nome = new HashMap<>();
        HashMap <String, String> cpf = new HashMap<>();

        //Adicionando
        nome.put("Matheus", 21);        cpf.put("111.111.111-11", "Matheus");
        nome.put("Nunes", 22);          cpf.put("222.222.222-11", "Nunes");
                                             
        System.out.println("O nome dele e a idade dele é " + nome);
        System.out.println("O CPF e o nome dele é " + cpf);
        
        //Acessar
        System.out.println("O usuário de nome: " + cpf.get("111.111.111-11"));

        //Interações
        for (Map.Entry <String, String> entry : cpf.entrySet()){
            String chave = entry.getKey();
            String valor = entry.getValue();
            System.out.println("Chave: " + chave + " - Valor: " + valor);
        }

        //Removendo
        System.out.println("O usuário de nome " + cpf.remove("222.222.222-11") + " foi removido");
    }
}
