package exercicioderepeticao;

public class EX10 {
    static void main() {

        int opcao = 1;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Sair");

            opcao++;

        } while (opcao != 3);

        System.out.println("Sistema encerrado");
    }
}
