package exercicioderepeticao;

public class EX08 {
    static void main() {
        int quantidadeProdutos = 5;
        double valorProduto = 20;
        double totalCompra = 0;

        for (int contador = 1; contador <= quantidadeProdutos; contador++) {
            totalCompra = totalCompra + valorProduto;
        }

        System.out.println("Quantidade de produtos: " + quantidadeProdutos);
        System.out.println("Valor de cada produto: R$ " + valorProduto);
        System.out.println("Total da compra: R$ " + totalCompra);

    }
}
