package pctExercicio01;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		System.out.println("digame um numero");
		Scanner ler = new Scanner(System.in);
		int num; 
num = ler.nextInt();

if (num %10 == 0) {
	System.out.println("o numero é divisivel por 10");
}if (num %5 == 0) {
		System.out.println("O numero é divisivel por 5");
}if (num %2 == 0) {
	System.out.println("O numero é divisivel por 2");
}else {
	System.out.println("Nao é divisivel po 2, 5, e 10");
		
}
		
		
		
		
		
		
		
	ler.close();
	}

}
