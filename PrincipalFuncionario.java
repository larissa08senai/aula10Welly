package aula10Well;


public class PrincipalFuncionario {
	public static void main(String[] args) {
		Jornada f1 = new Jornada(1," ddd", "8476-7878" , 9 , "novohiog", 80, 200) ;
		Horista f2 = new Horista(2 , "cvv" , "54645-477",  5 , "bwbRT", 500, 10 ) ; 
		PessoaJuridica f3 = new PessoaJuridica(3, "hah", "494615-1654", 6, "wnmm", 1500.0 , 30.0) ;
		
		System.out.println("informações de Jornada:");
		
		System.out.println(f1.calcularSalario());
		
		//
		System.out.println("informações de Horista:");
		
		System.out.println(f2.calcularSalario());
		//
		System.out.println("informações de PJ:");
		
		
		System.out.println(f3.calcularSalario());
	
		
		
	}
}
