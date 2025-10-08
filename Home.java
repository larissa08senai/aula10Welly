package aula10Well;


public class Home implements Computador{

		@Override
		public void ligar() {
			System.out.println("home ligando");
			
		}

		@Override
		public void reiniciar() {
			System.out.println("Home reiniciando");
			
		}

		@Override
		public void desligar() {
			System.out.println("Home desligado");
			
		}

		@Override
		public void carregandoSistema() {
			System.out.println("Apagando fotos de Home");
			
		}
		
		

	}



