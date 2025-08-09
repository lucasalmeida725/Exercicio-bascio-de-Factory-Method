package e;

public class MotoFactory extends VeiculoFactory {
	@Override
	public Veiculo Criar() {
		return new Moto();
	}
}
