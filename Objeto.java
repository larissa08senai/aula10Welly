package aula10Well;

public class Objeto {
	public static void main(String[] args) {
		Gamer pc00 = new Gamer ();
		Home pc01 = new Home ();
		
		pc00.carregandoSistema();
		pc00.desligar();
		pc00.reiniciar();
		pc00.ligar();
		
		System.out.println("________");
		
		pc01.carregandoSistema();
		pc01.desligar();
		pc01.reiniciar();
		pc01.ligar();
	}

}
