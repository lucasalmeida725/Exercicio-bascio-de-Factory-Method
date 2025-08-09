package e;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		VeiculoFactory factory;
		System.out.println("Voce esta dirigindo uma moto ou carro");
		String dirigir = sc.nextLine().toLowerCase();

		if (dirigir.equalsIgnoreCase("moto")) {
			factory = new MotoFactory();
		} else if (dirigir.equalsIgnoreCase("carro")) {
			factory = new CarroFactory();
		} else {
			System.out.println("Erro");
			return;
		}
		Veiculo v=factory.Criar();
		v.dirigir();
		
	}

}
