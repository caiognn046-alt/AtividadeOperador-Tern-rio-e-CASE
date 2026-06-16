package pctExercicio07;

import java.util.Scanner;

public class Exercicio07 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);

	        System.out.print("Digite o valor da compra: ");
	        double valor = scanner.nextDouble();

	        // Operador ternário
	        double valorFinal = (valor > 100) ? valor * 0.9 : valor;

	        System.out.println("Valor final: R$ " + valorFinal);

	        scanner.close();
	    }
	}
