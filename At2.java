package Tratamento_de_excessao;

import java.util.Scanner;

public class At2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Double x;

		System.out.println("Digite uma nota: ");
		try {
			x = ler.nextDouble();
			if (x >= 6)
				System.out.println("Você está aprovado!");
			else if (x < 6 && x > 4)
				System.out.println("Exame");
			else
				System.out.println("Reprovado");
			ler.close();

		} catch (Exception error) {
			System.out.println("Entrada inválida, use vírgula ao inserir!");
		}

	}

}
