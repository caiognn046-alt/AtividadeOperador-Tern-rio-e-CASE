package pctExercicio04;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
		int  prato, sobremesa, bebida;
		Scanner ler = new Scanner(System.in);
		prato = ler.nextInt(); 

System.out.println("Escolha um prato");
System.out.println("1 - Vegetariano");
System.out.println("2 - peixe");
System.out.println("3 - Frango");
System.out.println("4 - Carne");
switch(prato) {
case 1:
	System.out.println("voce escolheu o prato vegetariano que tem 180 cal");
	break;
case 2:
	System.out.println("voce escolheu o prato de peixe que tem 230 cal");
	break;
case 3:
	System.out.println("voce escolheu o prato de frango que tem 250 cal");
	break;
case 4:
	System.out.println("voce escolheu o prato de carne que tem 350 cal");
	break;
	
	
}
sobremesa = ler.nextInt();
System.out.println("Escolha uma sobremesa");
System.out.println("1 - Abacaxi");
System.out.println("2 - Sorvete diet");
System.out.println("3 - Mouse diet");
System.out.println("4 - Mouse chocolate");
switch(sobremesa) {
case 1:
	System.out.println("voce escolheu a sobremesa de Abacaxi que tem 75 cal");
	break;
case 2:
	System.out.println("voce escolheu a sobremesa de Sorvete diet que tem 110 cal");
	break;
case 3:
	System.out.println("voce escolheu a sobremesa de Mouse diet que tem 170  cal");
	break;
case 4:
	System.out.println("voce escolheu a sobremesa de Mouse chocolate que tem 200 cal");
	break;
	
	
}
bebida = ler.nextInt();
System.out.println("Escolha uma Bebida");
System.out.println("1 - Chá");
System.out.println("2 - Suco de laranja");
System.out.println("3 - Suco de melão");
System.out.println("4 - Refrigerante diet");
switch(bebida) {
case 1:
	System.out.println("voce escolheu o Chá que tem 20 cal");
	break;
case 2:
	System.out.println("voce escolheu o Suco de laranja que tem 70 cal");
	break;
case 3:
	System.out.println("voce escolheu o Suco de melão que tem 100 cal");
	break;
case 4:
	System.out.println("voce escolheu o Refrigerante diet que tem 65 cal");
	break;
	
	
}

	}

}
