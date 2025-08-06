package Tratamento_de_excessao;

import java.util.Scanner;

public class Ex2 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int a = 0, b = 0;

		try {
			System.out.print("Informe o primeiro valor: ");
			a = ler.nextInt();

			System.out.print("Informe o segundo valor: ");
			b = ler.nextInt();
		} catch (Exception erro) {
			System.out.println("Informe um valor do tipo inteiro!");
			System.exit(0);
		}

		System.out.println("Resultados: ");
		System.out.println("Soma: " + (a + b));
		System.out.println("Subtração: " + (a - b));
		System.out.println("Multiplicação: " + (a * b));
		try {
			System.out.println("Divisão inteia: " + (a % b));
			System.out.println("Divisão exata: " + ((double) a / b));
		} catch (Exception erro) {
			System.out.println("Não existe divisão por 0!!");
		}
	}
}
