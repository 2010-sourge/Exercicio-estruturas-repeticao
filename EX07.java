package exercicioderepeticao;

public class EX07 {
    static void main() {
        int quantidadeVendas = 8;
        int contador = 1;
        double valorVenda = 50;
        double faturamentoTotal = 0;

        while (contador <= quantidadeVendas) {
            faturamentoTotal = faturamentoTotal + valorVenda;
            contador++;
        }

        System.out.println("Quantidade de vendas: " + quantidadeVendas);
        System.out.println("Faturamento total: R$ " + faturamentoTotal);

    }
}
