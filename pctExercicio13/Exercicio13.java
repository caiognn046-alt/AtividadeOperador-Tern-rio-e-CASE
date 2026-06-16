package pctExercicio13;

import java.util.Scanner;

public class Exercicio13 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

        System.out.print("Digite o primeiro lado: ");
        double a = ler.nextDouble();

        System.out.print("Digite o segundo lado: ");
        double b = ler.nextDouble();

        System.out.print("Digite o terceiro lado: ");
        double c = ler.nextDouble();

        if (a == b && b == c) {
            System.out.println("Equilátero");
        } else if (a == b || a == c || b == c) {
            System.out.println("Isósceles");
        } else {
            System.out.println("Escaleno");
        }

        ler.close();
    }
}

	


