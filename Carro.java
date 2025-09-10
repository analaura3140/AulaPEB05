package aula05Atividades;

public class Carro implements Veiculos {

	public void ligar() {
		System.out.println("O carro está está ligado.");
	}
		
    public void desligar() {
	System.out.println("O carro não está ligado.");
}

    public void manobrar() {
	System.out.println("O carro está sendo manobrado.");
	}

    public void engatar() {
	System.out.println("O carro está sendo engatado.");
}

    public void acelerar() {
	System.out.println("O carro está acelerando.");
}

    public void frear() {
	System.out.println("O carro não está freando.");
}
}
