package pctExercicio08;

import java.util.Scanner;

public class Exercicio08 {

	public static void main(String[] args) {
		  Scanner scanner = new Scanner(System.in);

	        // Entrada de dados
	        System.out.print("Digite o usuário: ");
	        String usuario = scanner.nextLine();

	        System.out.print("Digite a senha: ");
	        String senha = scanner.nextLine();

	        // Verificação
	        if (usuario.equals("admin") && senha.equals("123")) {
	            System.out.println("Acesso permitido!");
	        } else {
	            System.out.println("Acesso negado!");
	        }

	        scanner.close();
	    }
	}
