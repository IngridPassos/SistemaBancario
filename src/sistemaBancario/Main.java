package sistemaBancario;

public class Main {
	public static void main(String[] args) {
		ContaBancaria c = new ContaBancaria("001-1", 200);
		c.exibirSaldo();
		c.depositar(300);
		c.exibirSaldo();
	}
}
