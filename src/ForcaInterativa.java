import java.util.Scanner;

public class ForcaInterativa {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====================");
        System.out.println("   JOGO DA FORCA   ");
        System.out.println("====================\n");

        // variáveis do jogo - "ingredientes a declarar."
        String palavraSecreta = "LUA"; // Palavra a ser adivinhada...

        // Regras do jogo...

        int tentativasRestantes = 3;
        int letrasAcertadas = 0;
        String letrasDescobertas = "---"; // Representação visual como dica...

        System.out.println("Tema: Espaço / Exploração Espacial");
        System.out.println("Adivinhe a palavra secreta e ganhe um prêmio secreto!");
        System.out.println("Dica: é o lugar onde o homem pisou no espaço pela primeira vez.");

        // Loop simples do jogo

        while (tentativasRestantes > 0 && letrasAcertadas < 3) {

            System.out.println("Palavra: " + letrasDescobertas);
            System.out.println("Tentativas Restantes: " + tentativasRestantes);

            System.out.println("\nDigite uma letra: ");
            String letra = scanner.nextLine().toUpperCase();

            // Verificar se a letra está na palavra
            if (letra.length() == 1) {
                char letraDigitada = letra.charAt(0);

                if (palavraSecreta.contains(letra)) {
                    System.out.println("ACERTOU! A LETRA " + letra + " está na palavra.");

                    // atualiza a palavra descoberta
                    if (letraDigitada == 'L') letrasDescobertas = "L _ _";
                    else if (letraDigitada == 'U') letrasDescobertas = " _ U _";
                    else if (letraDigitada == 'A') letrasDescobertas = " _ _ A";

                    letrasAcertadas++;
                } else {
                    System.out.println("Errou a letra " + letra + "não está na palavra.");
                    tentativasRestantes--;
                }
            } else {
                System.out.println("Por favor digite apenas uma letra!");
            }

            System.out.println("..............................................");


        }

        // Resultado final...
        System.out.println("\n======================================");
        if (letrasAcertadas == 3) {
            System.out.println("Parabéns! Você acertou a palavra: " + palavraSecreta);
            System.out.println("O Astronauta sobriviveu a missão, chegou a " + palavraSecreta + ".");
        } else {
            System.out.println("Game Over!!! Tenta Novamente...");
            System.out.println("O oxigênio acabou, fim de Jogo...");
        }

        System.out.println("================================");
        scanner.close();
    }
}
