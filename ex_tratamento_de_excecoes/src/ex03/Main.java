package ex03;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[5];

        nomes[0] = "João";
        nomes[1] = "Bruna";
        nomes[2] = "Matheus";
        nomes[3] = "Carla";
        nomes[4] = "Pedro";

        System.out.print("Qual usuário você deseja ver? ");
        String usuario = sc.nextLine();

        try{
            int u = Integer.parseInt(usuario);
            System.out.println("O nome do " + u + "º " + " é: " + nomes[u]);
        }catch(NumberFormatException erro){
            System.out.println("Digite apenas números.");
        }catch(ArrayIndexOutOfBoundsException erro){
            System.out.println("Digite apenas número de 0 a 4");
        }finally{
            System.out.println("Consulta encerrada");
        }
        
        sc.close();
    }   
}
