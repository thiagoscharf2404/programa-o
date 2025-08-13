package com.mycompany.teste;
import java.util.Scanner;
public class Teste {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int idade = s.nextInt();
        System.out.println("Digite sua idade" + idade);
        
        if (idade >= 18){
            System.out.println("Você é maior de idade");
        }else{
            System.out.println("Você é menor de idade");
        }
        
    }
}
