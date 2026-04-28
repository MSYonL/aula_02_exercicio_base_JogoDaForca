// Bora fazer o cálculo do mês...

public class ContasMes {
    public static void main(String[] args) {
        int aluguel_prestacao = 3000;
        int energia_eletrica = 300;
        int agua = 160;
        int alimento = 2100;
        int passeio = 300;
        int educacao = 900;
        int prestacao_carro = 1899;

        int total_mensal = aluguel_prestacao + energia_eletrica  + agua + alimento + passeio + educacao + prestacao_carro;
        System.out.println("Total mensal: R$ " + total_mensal);
        System.out.println("Total custos semestral: R$ " + total_mensal * 6);
        System.out.println("Total custos anual: R$ " + total_mensal * 12);
    }
}
