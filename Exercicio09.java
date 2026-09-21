package flamingo.aprendendo.basico.exercicio;

import java.util.Scanner;

public class Exercicio09 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int tentativas = 0;

        do {
            tentativas++;

            System.out.println("Tentando fazer login...");
        } while (tentativas < 3);
        System.out.println("Numero maximo de tentativas atigindas");

        sc.close();
    }
}
