package pctExercicio02;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
double IMC, peso, altura;
System.out.println("digite seu peso");
peso=ler.nextDouble();
System.out.println("digite sua altura");
altura=ler.nextDouble();
		IMC = peso/(altura*altura);
		
if(IMC <= 18.5) {
System.out.println("voce esta abaixo do peso "+ IMC);
} else if(IMC <= 25) {
System.out.println("voce esta com o peso normal "+ IMC);
}else  if(IMC <= 30) {
System.out.println("voce esta sobrepeso "+ IMC);
}else  if(IMC <= 40) {
System.out.println("voce esta em obesidade "+ IMC);
}else if(IMC > 40) {
System.out.println("voce esta em obesidade Mórbida "+ IMC);
}
		
		
		
ler.close();
	}

}
