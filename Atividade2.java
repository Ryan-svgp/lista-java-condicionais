package projetoEmJava;

import java.util.Scanner;

public class Atividade2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Medida do primeiro lado: ");
        double l1 = leitor.nextDouble();
        
        System.out.print("Medida do segundo lado: ");
        double l2 = leitor.nextDouble();
        
        System.out.print("Medida do terceiro lado: ");
        double l3 = leitor.nextDouble();

        // Guarda o resultado da validação em uma variável booleana
        boolean ehTriangulo = (l1 + l2 > l3) && (l1 + l3 > l2) && (l2 + l3 > l1);

        if (ehTriangulo) {
            System.out.print("Triângulo validado! Tipo: ");
            
            if (l1 == l2 && l2 == l3) {
                System.out.println("EQUILÁTERO.");
            } else if (l1 != l2 && l1 != l3 && l2 != l3) {
                System.out.println("ESCALENO.");
            } else {
                System.out.println("ISÓSCELES.");
            }
        } else {
            System.out.println("Erro: Essas medidas não formam um triângulo válido.");
        }
        
        leitor.close();
    }
}