package ex02;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        boolean correto = false;
        
        while(!correto){
            try{
                System.out.print("Quantos anos você tem? ");
                String anos = sc.nextLine();
                int idade = Integer.parseInt(anos);

                int r1 = idade * 2;
                int r2 = idade * 4;

                System.out.println("Sua idade mutiplicada por 2 é: " + r1);
                System.out.println("Sua idade mutiplicada por 4 é: " + r2);

                correto = true;
            }catch(NumberFormatException erro){
                System.out.println("Dá próxima vez digite apenas números por favor" + erro.getMessage() + " Tente novamente.");
            }
        }
        sc.close();
    }
}





