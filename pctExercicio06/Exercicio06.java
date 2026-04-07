package pctExercicio06;

import java.util.Scanner;

public class Exercicio06 {

	public static void main(String[] args) {
 Scanner ler = new Scanner(System.in);
 double num1, num2;
 char alg;
 System.out.println("digite dois numeros");
num1 = ler.nextDouble();
num2 = ler.nextDouble();
System.out.println("digite um algarismo desses (+,-,*,/)");
alg = ler.next().charAt(0);
switch(alg) {
case '+':
	System.out.println(num1 + num2);
case '-':
		System.out.println(num1 - num2);
case '*':
	System.out.println(num1 * num2);
case '/':
	System.out.println(num1 / num2);
}
	}

}
