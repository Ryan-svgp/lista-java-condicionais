package projetoEmJava;

import java.util.Locale;
import java.util.Scanner;

public class Atividade3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
       
        System.out.println("--- CALCULADORA DE IMC ---");
        System.out.print("Digite seu peso em kg : ");
        double peso = scan.nextDouble();
        
        System.out.print("Digite sua altura em centimetros : ");
        int alturaCm = scan.nextInt();
        
        double alturaMetros = (double) alturaCm / 100;
        
        // Correção: Adicionado o operador de multiplicação (*)
        double imc = peso / (alturaMetros * alturaMetros);
        
        System.out.println("\n-------------------------");
        System.out.printf("Peso informado: %.1f kg\n", peso);
        System.out.printf("Altura informada: %d cm (%.2f m)\n", alturaCm, alturaMetros);
        System.out.printf("Seu IMC final é: %.2f\n", imc);
        System.out.print("Classificação: ");
        
        if (imc < 16) {
            System.out.println("Magreza grave");
        } else if (imc < 17) {
            System.out.println("Magreza moderada");
        } else if (imc < 18.5) {
            System.out.println("Magreza leve");
        } else if (imc < 25) {
            System.out.println("Saudável");
        } else if (imc < 30) {
            System.out.println("Sobrepeso");
        } else if (imc < 35) {
            System.out.println("Obesidade Grau I");
        } else if (imc < 40) {
            System.out.println("Obesidade Grau II (severa)");
        } else { // Correção: Isolando o Grau III no else final
            System.out.println("Obesidade Grau III (mórbida)");
        }
        
        scan.close();
    }
}