package Tratamento_de_excessao;

import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		int a, b, c;
		Scanner ler = new Scanner(System.in);
		a = 10;
		System.out.println("Digite um número: ");
		b = ler.nextInt();
		c = a / b;
		System.out.println("Valor de c: " + c);

	}

}
