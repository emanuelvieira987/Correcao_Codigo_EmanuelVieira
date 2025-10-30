import java.util.Scanner;

public class Gasolina {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ==== SEÇÃO DE PREÇOS ====
        double precoAlcool = 1.90;
        double precoGasolina = 2.50;
        double desconto = 0;

        double valorSemDesconto, valorComDesconto;

        // ==== ENTRADAS ====
        System.out.println("=== POSTO DE GASOLINA ===");
        System.out.print("Digite o tipo de combustível (A - Álcool, G - Gasolina): ");
        String tipo = input.nextLine().trim().toUpperCase();

        System.out.print("Digite a quantidade de litros: ");
        double litros = input.nextDouble();

        // ==== ESTRUTURA DE DECISÃO ====
        if (tipo.equals("A")) {
            // Álcool
            if (litros <= 20) {
                desconto = 0.03; // 3%
            } else {
                desconto = 0.05; // 5%
            }

            valorSemDesconto = litros * precoAlcool;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);

            System.out.println("\n=== NOTA DO ABASTECIMENTO ===");
            System.out.println("Tipo de combustível: Álcool");
            System.out.println("Quantidade de litros: " + litros);
            System.out.printf("Valor sem desconto: R$ %.2f%n", valorSemDesconto);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);

        } else if (tipo.equals("G")) {
            // Gasolina
            if (litros <= 20) {
                desconto = 0.04; // 4%
            } else {
                desconto = 0.06; // 6%
            }

            valorSemDesconto = litros * precoGasolina;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);

            System.out.println("\n=== NOTA DO ABASTECIMENTO ===");
            System.out.println("Tipo de combustível: Gasolina");
            System.out.println("Quantidade de litros: " + litros);
            System.out.printf("Valor sem desconto: R$ %.2f%n", valorSemDesconto);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);

        } else {
            // Tipo inválido
            System.out.println("Tipo de combustível inválido! Use 'A' para Álcool ou 'G' para Gasolina.");
        }

        input.close();
    }
}
