package projetoEmJava;

import java.util.Locale;
import java.util.Scanner;

public class Atividade1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        

        System.out.println("Digite a quantidade de anos completos em serviço:");
        int tempoServico = scan.nextInt();
        
        System.out.println("Valor do salário:");
        double salario = scan.nextDouble(); 
        
        double bonus;
        
        if (tempoServico > 5) {
            bonus = 0.05;
        } else {
            bonus = 0.013;
        }
        
        double valorBonus = salario * bonus;
        double salarioAtualizado = salario + valorBonus;
        
        System.out.println("\n--- Resumo do Reajuste ---");
        System.out.println("Tempo de serviço: " + tempoServico + " anos");
        System.out.println("Salário antigo: R$ " + salario);
        System.out.printf("Valor líquido do bônus: R$ %.2f\n", valorBonus);
        System.out.printf("Novo salário: R$ %.2f\n", salarioAtualizado);
        
        scan.close();
    }
}