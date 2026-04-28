import java.util.Scanner;

public class neoMatrix {

    public static void main(String[] args) {
        System.out.println("Hello Neo, Wake up!!!");
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite aqui seu numero favorito: ");
        int num1 = scanner.nextInt();
        System.out.println("digite outro numero: ");
        int num2 = scanner.nextInt();
        System.out.println("digite outro numero: ");
        int num3 = scanner.nextInt();

        int soma = num1 + num2 + num3;
        int subtracao = num1 - num2 + num3;
        int multiplicacao = num1 * num2 + num2 * num3;
        int divisao = num1 / num2 / num3;

        System.out.println("Parabéns Neo, você nos informou o CODEX.");
        System.out.println("A soma do CODEX será o número inicial da senha, digito 1 da Senha. " + soma);
        System.out.println("A substração será o número seguinte da senha do CODEX, digito 2 da Senha. " + subtracao);
        System.out.println("A divisão será o número seguinte da senha do CODEX, digito 3 da Senha. " + divisao);
        System.out.println("A multiplicação será o número seguinte da senha do CODEX, digito 4 da Senha. "  + multiplicacao);
        System.out.println("A senha final do CODEX é: " + soma +  subtracao + divisao + multiplicacao);
    }
}
