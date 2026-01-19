package sistemaBancario;

public class ContaBancaria {
	private String numeroConta;
	protected double saldo;
	
	public ContaBancaria(String numeroConta, double saldoInicial){
		this.numeroConta = numeroConta;
		
		if(saldoInicial < 0) {
			saldoInicial = 0;
		}
		
		this.saldo = saldoInicial;
	}
	
	public String getNumeroConta() {
		return this.numeroConta;
	}

	public double getSaldo() {
		return this.saldo;
	}
	
	public void depositar(double valor) {
		if(valor <= 0 ) {
			System.out.println("Depósito deve ser maior que zero!!!");
		}else {
			this.saldo += valor;
			System.out.printf("Depósito de R$ %.2f realizado na conta %s. %n", valor, this.numeroConta);
		}
	}
	
	public boolean sacar(double valor) {
		if(valor <= 0) {
			System.out.println("Saque deve ser maior que zero!");
		}
		
		if(valor > saldo) {
			System.out.println("Saldo insuficiente!!!");
		}
		
		this.saldo -= valor;
		System.out.printf("Conta %s | Saldo: R$ %.2f realizado na conta %s. %n", this.numeroConta, this.saldo);
		
		return true;
	}
	
	public void exibirSaldo() {
		System.out.printf("Depósito de R$ %.2f %n", this.numeroConta);
	}
}