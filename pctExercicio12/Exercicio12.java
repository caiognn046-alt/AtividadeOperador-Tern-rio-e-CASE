package pctExercicio12;

import java.util.Scanner;

public class Exercicio12 {

	public static void main(String[] args) {
		   Scanner ler = new Scanner(System.in);

	        System.out.print("Digite um número: ");
	        int numero = ler.nextInt();

	        if (numero % 3 == 0 && numero % 5 == 0) {
	            System.out.println("Múltiplo de 3 e 5");
	        } else if (numero % 3 == 0) {
	            System.out.println("Apenas múltiplo de 3");
	        } else if (numero % 5 == 0) {
	            System.out.println("Apenas múltiplo de 5");
	        } else {
	            System.out.println("Nenhum");
	        }

	        ler.close();
	    }
	}
