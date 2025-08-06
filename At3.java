package Tratamento_de_excessao;

import java.util.Scanner;

public class At3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		double v1 = 0, v2 = 0, v3=0;
		try {
		System.out.println("Informe o valor 1: ");
		v1 = ler.nextDouble();
		System.out.println("Informe o valor 2: ");
		v2 = ler.nextDouble();
		System.out.println("Informe o valor 3: ");
		v3 = ler.nextDouble();
		
		
	   }catch(Exception error) {
		System.out.println("Digite um valor numérico!");
		
			}
		if (v1== v2 && v1==v3) {
			System.out.println(" Os valores são iguais!");}
			
		else if (v1> v2 && v1>v3) {
			System.out.println("O valor 1 é o maior!");
		
	}
		else if (v2> v1 && v2>v3) {
			System.out.println("O valor 2 é o maior!");}

		else{
			System.out.println("O valor 3 é o maior! ");}}}
			
	
