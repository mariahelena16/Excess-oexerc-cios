package Tratamento_de_excessao;

import java.util.ArrayList;
import java.util.Scanner;

public class At1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		ArrayList<String> nomes = new ArrayList<>();
		nomes.add("Alice");
		nomes.add("George");
		nomes.add("Peppa");
		try {
			System.out.println("Nome " + nomes.get(5));

		} catch (Exception error) {
			System.out.println("Existem apenas 3 nomes!");
			
	}
}}
