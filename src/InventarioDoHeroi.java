import java.sql.SQLOutput;
import java.util.Scanner;

public class InventarioDoHeroi {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("          INVENTÁRIO DO HEROÍ - Aula 04");
        System.out.println("            Professor Ricardo Marcel");
        System.out.println("==========================================\n");

        // ============= ARRAYS ================================
        String[] itens = {
                "Espada de Ferro",
                "Poção de Vida",
                "Arco de Madeira",
                "Flechas",
                "Escudo de Madeira"
        };

        int[] quantidades = {1, 5, 1, 20, 1};

        // Salva as quantidade inicias para comparar depois
        int[] quantidadesIniciais = quantidades.clone();

        boolean continuar = true;

        while (continuar) {
            exibirInventario(itens, quantidades);
            System.out.println("\nO que deseja fazer?");
            System.out.println("1 - Adicionar Itens");
            System.out.println("2 - Finalizar e ver itens escolhidos");
            System.out.print("Escolha (1 ou 2): ");

            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpa buffer

            if (opcao == 1) {
                System.out.println("\nDigite o indice do item (0 a 4): ");
                int indice = scanner.nextInt();
                scanner.nextLine();

                if (indice >= 0 && indice < 5) {
                    System.out.println("Quantas unidades quer adicinar? ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();

                    quantidades[indice] = qtd;
                    System.out.println("✅" + qtd + " unidade(s) de " + itens[indice] + " adicionada(s)\n");
                } else {
                    System.out.println("❌ Indice inválido! Use números entre 0 e 4. \n");
                }
            } else if (opcao == 2) {
                continuar = false;
            } else {
                System.out.println("❌ Opção inválida!\n");
            }
        }

        // =============================== FINAL DO PROGRAMA ========================
        System.out.println("\n" + "=".repeat(60));
        System.out.println(" ITENS QUE VOCÊ ESCOLHEU / ADICIONOU NESTA SESSÃO");
        System.out.println("=".repeat(60));

        exibirItensEscolhidos(itens, quantidades, quantidadesIniciais);

        System.out.println("\nObrigado por usar o Inventário do Herói!");
        System.out.println("Até a próxima aula! \uD83D\uDE80");

        scanner.close();
    }

    // ===================== INVENTÁRIO COMPLETO =====================
    public static void exibirInventario(String[] itens, int[] quantidades) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("       \uD83D\uDCE6INVENTÁRIO DO HERÓI         ");
        System.out.println("=".repeat(60));

        int totalItens = 0;
        int slotsOcupados = 0;

        for (int i = 0; i < quantidades.length; i++) {
            String status = (quantidades[i] > 0) ? "✅" : "❌ Esgotado";
            System.out.printf("%d | %-22s | %3d unid. | %s\n",
                    i, itens[i], quantidades[i], status);

            totalItens+= quantidades[i];
            if (quantidades[i] > 0) slotsOcupados++;
        }

        System.out.println("=".repeat(60));
        System.out.printf(" \uD83D\uDCCATOTAL DE ITENS: %d\n", totalItens);
        System.out.printf(" \uD83D\uDCCDSLOTS OCUPADOS: %d / %d\n", slotsOcupados, itens.length);
        System.out.printf(" \uD83C\uDF92CAPACIDADE: %.0f%%\n", (slotsOcupados / (double)itens.length) * 100);

    }
    // ================== NOVO MÉTODO: MOSTRA APENAS OS ITENS ESCOLHIDOS ===================

    public static void exibirItensEscolhidos(String[] itens, int[] quantidades, int[] iniciais){
        boolean algumItemEscolhido = false;

        for (int i = 0; i < quantidades.length; i++) {
            int adicionado = quantidades[i] - iniciais[i];

            if (adicionado > 0) {
                algumItemEscolhido = true;
                System.out.printf("%d | %-22s | +%d unid. (Total: %d)\n",
                i, itens[i], adicionado, quantidades[i]);
            }
        }

        if (!algumItemEscolhido){
            System.out.println("Nenhum item foi adicionado nesta sessão.");
        }

        System.out.println("=".repeat(60));
    }

}
