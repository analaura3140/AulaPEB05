package aula05Atividades;

public class CarroPrincipal {

	public static void main(String[] args) {
		
		Carro ferrari = new Carro();
		Carro fusca = new Carro();
		
		ferrari.ligar();
		ferrari.desligar();
		ferrari.manobrar();
		ferrari.engatar();
		ferrari.acelerar();
		ferrari.frear();
		
		System.out.println("");
		
		fusca.ligar();
		fusca.desligar();
		fusca.manobrar();
		fusca.engatar();
		fusca.acelerar();
		fusca.frear();

	}

}
