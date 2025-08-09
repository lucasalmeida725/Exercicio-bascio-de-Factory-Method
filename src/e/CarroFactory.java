package e;

public class CarroFactory extends VeiculoFactory {
	@Override
	public Veiculo Criar() {
		return new Carro();
	}
}
