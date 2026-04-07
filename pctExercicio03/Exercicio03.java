package pctExercicio03;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		System.out.println("diga-me o seu saldo medio do ultimo ano");
		double salario;
		salario = ler.nextDouble();
		
		if (salario <= 500) {
			System.out.println("Sem credito");
		} else if (salario>= 501 && salario <= 1000) {
			System.out.println("Valode de credito de 30%");
		} else if (salario>= 1001 && salario <= 3000) {
			System.out.println("Valode de credito de 40%");
		} else if (salario> 3000) {
			System.out.println("Valode de credito de 50%");
		}

		System.out.println("o saldo medio é de: " + salario );
		ler.close();

	}

}
