package projetoEmJava;

import java.util.Scanner;

public class Atividade5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Usando Text Block (suportado em versões mais recentes do Java)
        String menu = """
                --- CARDÁPIO DIGITAL ---
                [1] Pizza
                [2] Hambúrguer
                [3] Salada
                [4] Bebida
                ------------------------
                O que você deseja pedir? """;
        
        System.out.print(menu);
        String escolha = sc.next();

        System.out.println("\n*** DETALHES DO SEU PEDIDO ***");

        // Trocando o switch por if/else encadeado
        if (escolha.equals("1") || escolha.equalsIgnoreCase("Pizza")) {
            System.out.println("Item: Pizza Calabresa\nIngredientes: Molho, mussarela, calabresa e orégano.\nValor: R$ 40,00");
        } else if (escolha.equals("2") || escolha.equalsIgnoreCase("Hambúrguer") || escolha.equalsIgnoreCase("Hamburguer")) {
            System.out.println("Item: Hambúrguer Artesanal\nIngredientes: Pão artesanal, 180g de carne, cheddar e bacon.\nValor: R$ 28,00");
        } else if (escolha.equals("3") || escolha.equalsIgnoreCase("Salada")) {
            System.out.println("Item: Salada Grega\nIngredientes:  Tomate, pepino, cebola roxa, azeitonas pretas, queijo feta (ou branco), azeite e orégano.\nValor: R$ 15,99");
        } else if (escolha.equals("4") || escolha.equalsIgnoreCase("Bebida")) {
            System.out.println("Item: Coca-Cola lata\nIngredientes: 500ml \nValor: R$ 5,00");
        } else {
            System.out.println("Opção inválida. Por favor, tente novamente.");
        }

        sc.close();
    }
}