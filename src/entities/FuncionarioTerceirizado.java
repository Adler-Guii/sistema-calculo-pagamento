package entities;

public class FuncionarioTerceirizado extends Funcionario {

	private double despesasAdicional ;
	
	public FuncionarioTerceirizado(String nome, int horasTrabalhadas, double valorDaHoraTrabalhada, double despesasAdicional) {
		super(nome, horasTrabalhadas, valorDaHoraTrabalhada);
		this.despesasAdicional = despesasAdicional;
	}

	@Override
	public double pagamento() {
		return super.pagamento() + despesasAdicional * 1.1;
	}
	
	
	
}
