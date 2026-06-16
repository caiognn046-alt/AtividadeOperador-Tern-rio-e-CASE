package pctExercicio10;

public class Exercicio10 {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor do IMC: ");
        double imc = scanner.nextDouble();

        int faixa = (int) imc;

        switch (faixa) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                System.out.println("Magro");
                break;

            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                System.out.println("Normal");
                break;

            default:
                System.out.println("Acima do peso");
                
        }

        scanner.close();
    }
}
