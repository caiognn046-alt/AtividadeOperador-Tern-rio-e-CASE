package pctExercicio11;

public class Execicio11 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        int opcao;
        double saldo = 1000.0; // saldo inicial

        System.out.println("=== MENU ===");
        System.out.println("1 - Ver saldo");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sair");
        System.out.print("Escolha uma opção: ");
        opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Saldo atual: R$ " + saldo);
                break;

            case 2:
                System.out.print("Digite o valor para depósito: ");
                double deposito = scanner.nextDouble();
                saldo += deposito;
                System.out.println("Novo saldo: R$ " + saldo);
                break;

            case 3:
                System.out.println("Saindo...");
                break;

            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}