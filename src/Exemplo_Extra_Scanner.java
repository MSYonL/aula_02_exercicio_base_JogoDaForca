import java.util.Scanner;

public class Exemplo_Extra_Scanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu endereço: ");
        String ender = scanner.nextLine();
        System.out.println("Digite sua profissão: ");
        String prof = scanner.nextLine();
        System.out.println("Digite sua idade: ");
        byte idade = scanner.nextByte();
        System.out.println("Seu endereço é: " + ender);
        System.out.println("Sua profissão é: " + prof);
        System.out.println("Sua Idade é: " + idade);
        scanner.close();
    }
}

