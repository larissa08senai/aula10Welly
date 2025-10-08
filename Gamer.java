package aula10Well;


public class Gamer implements Computador {

	@Override
	public void ligar() {
		System.out.println("gamer ligando");
		
	}

	@Override
	public void reiniciar() {
		System.out.println("Gamer infectado");
		
	}

	@Override
	public void desligar() {
		System.out.println("Gamer desligado");
		
	}

	@Override
	public void carregandoSistema() {
		System.out.println("Gamer Sobrecarregado");
		
	}
	
	

}

