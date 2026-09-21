package flamingo.aprendendo.basico.exercicio;

import java.util.Scanner;

public class Exercicio08 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int quantidadeProdutos;
        double valorProdutos;
        double valorTotal=0;
        String resultado;

        System.out.println("Quantidade de produtos:");
        quantidadeProdutos = sc.nextInt();

        System.out.println("Digite o  valor de cada produto: R$");
        valorProdutos = sc.nextDouble();

        for (int i = 1; i <= quantidadeProdutos; i++) {
            valorTotal = valorTotal + valorProdutos;
        }
        System.out.println("Valor total: R$" + valorTotal);
    }
}
