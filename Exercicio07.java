package flamingo.aprendendo.basico.exercicio;

import java.util.Scanner;

public class Exercicio07 {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int quantidadeVendas;
        double valorVenda = 50;
        double faturamentoTotal = 0;
        int contador = 1;

        System.out.print("Digite a quantidade de vendas:");
        quantidadeVendas = sc.nextInt();

        while (contador <= quantidadeVendas) {
            faturamentoTotal = faturamentoTotal + valorVenda;
            contador++;
        }
        System.out.println("Quantidade de vendas:" + quantidadeVendas);
        System.out.println("Faturamento total:" + faturamentoTotal);

        sc.close();
    }
}
