package aula05Atividades;

import java.util.Scanner;

public class Calculos implements InterfaceCalculos {
	
Scanner scanner = new Scanner(System.in);
	public void somar() {
		System.out.println("Digite o primeiro valor da soma: ");
		double numero1 = scanner.nextDouble();
		System.out.println("Digite o segundo valor da soma: ");
		double numero2 = scanner.nextDouble();
		double resultado = numero1+numero2;
		System.out.println("resultado é: " + resultado);
	}
	public void subtrair() {
		System.out.println("Digite o primeiro valor da subtração: ");
		double numero1 = scanner.nextDouble();
		System.out.println("Digite o segundo valor da subtração: ");
		double numero2 = scanner.nextDouble();
		double resultado = numero1-numero2;
		System.out.println("resultado é: " + resultado);
	}
	public void multiplicar() {
		System.out.println("Digite o primeiro valor da multiplicação: ");
		double numero1 = scanner.nextDouble();
		System.out.println("Digite o segundo valor da multiplicação: ");
		double numero2 = scanner.nextDouble();
		double resultado = numero1*numero2;
		System.out.println("resultado é: " + resultado);
	}
	public void dividir() {
		System.out.println("Digite o primeiro valor do dividendo: ");
		double numero1 = scanner.nextDouble();
		System.out.println("Digite o segundo valor do divisor: ");
		double numero2 = scanner.nextDouble();
		double resultado = numero1/numero2;
		System.out.println("resultado é: " + resultado);
	}
	public void exponencial() {
		System.out.println("Digite o número que será elevado: ");
		double numero1 = scanner.nextDouble();
		System.out.println("Digite o expoente: ");
		double numero2 = scanner.nextDouble();
		double resultado = Math.pow(numero1, numero2);
		System.out.println("resultado é: " + resultado);
	}
}
