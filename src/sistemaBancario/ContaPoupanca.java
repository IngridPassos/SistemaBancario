package sistemaBancario;

public class ContaPoupanca extends ContaBancaria{
	private static final double SALDO_MINIMO = 50.0;
	
	public ContaPoupanca(String numeroConta, double saldoInicial) {
		super(numeroConta, saldoInicial);
	}
	
	public boolean sacar(double valor) {
		if(valor <= 0) {
			System.out.println("Saque deve ser maior que zero!");
		}
		
		if(valor > saldo) {
			System.out.println("Saldo insuficiente!!!");
		}
		
		if(saldo - valor < SALDO_MINIMO) {
			System.out.printf("Operação negada: a poupança deve ter saldo mínimo de R$ %2f,.%n", SALDO_MINIMO);
		}
		
		this.saldo -= valor;
		System.out.printf("Conta %s | Saldo: R$ %.2f realizado na conta %s. %n", getNumeroConta(), this.saldo);
		
		return true;
	}
}
