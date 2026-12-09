import java.util.HashMap;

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
        
    }
}
