package agregacao;

public class Carro {
	private String modelo;
	private motor motor;

	public Carro(String modelo, motor motor) {
		this.modelo = modelo;
		this.motor = motor;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
}
