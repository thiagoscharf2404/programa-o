package com.mycompany.mavenproject1;
import java.util.Scanner;
public class Mavenproject1 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        float nota1 = s.nextFloat();
        System.out.println("Digite a nota 1: " +nota1);
        float nota2 = s.nextFloat();
        System.out.println("Digite a nota 1: " +nota2);
        
        float media = (nota1 + nota2)/ 2;
        
        if (media >= 60){
            System.out.println("Você passou " +media);
        }else{
            System.out.println("Você foi reprovado" +media);
        }
    }
}