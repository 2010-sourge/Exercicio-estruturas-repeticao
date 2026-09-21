package flamingo.aprendendo.basico.exercicio;

public class Exercicio04 {
    static void main() {
        int numero = 1;
        int soma = 0;

        while (numero <= 100) {
            soma = soma + numero;
            numero++;
        }
        System.out.println("A soma de 1 até 100 é:" + soma);
    }
}
