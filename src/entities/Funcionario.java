package entities;

public class Funcionario {

    private String nome;
    private int horasTrabalhadas;
    private double valorDaHoraTrabalhada;

    public Funcionario(String nome, int horasTrabalhadas, double valorDaHoraTrabalhada) {
        this.nome = nome;
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorDaHoraTrabalhada = valorDaHoraTrabalhada;
    }

	public String getNome() {
		return nome;
	}

	public double pagamento() {

		return horasTrabalhadas * valorDaHoraTrabalhada;
	}

	@Override
	public String toString() {
		return nome + "- R$ " + String.format("%.2f", pagamento());
	}
	
}