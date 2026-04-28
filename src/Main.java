// aula 02, bora conhecer as variáveis

public class Main {
    public static void main(String[] args) {
       /* String nome;
        nome = "Mauricio";
        String sobrenome;
        sobrenome = " J. Ribas";
        byte idade;
        idade = 32;
        System.out.println(nome + sobrenome);
        System.out.println(idade + " Anos");*/

        //-----------------------------------------------
        //nome > sobrenome > endereço > idade > experiencia profissonal

        String nome = "Maurício";
        String sobrenome = "J. Ribas";
        String endereco = "Rua Alberto Kofke, 256";
        String experienciaProfissional = "Monitor Interno";
        byte idade = 32;

        System.out.print("nome: " + nome);
        System.out.println(" " + sobrenome + ".");
        System.out.println("Experiencia Profissional: " + experienciaProfissional + ".");
        System.out.println("Endereço: " + endereco);
        System.out.println("Idade: " + idade + " Anos.");

    }
}