package ex01;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int N1 = sc.nextInt();
        try{

            System.out.print("Digite o segundo número inteiro: ");
            int N2 = sc.nextInt();
            int resultado = N1 / N2;
            System.out.println("A divisão desses dois números é: " + resultado);

        }catch(ArithmeticException erro){
            System.out.println("Não coloque o número zero " + erro.getMessage());
        }
        
        sc.close();
    }
}
