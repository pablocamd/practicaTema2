package es.studium.PracticaTema2;

public class Cuenta
{
	private int numero;
	private int saldo;
	private Cliente cliente;

	public Cuenta(int numero, int saldo, Cliente cliente)
	{
		this.numero = numero;
		this.saldo = saldo;
		this.cliente = cliente;
	}

	public int getNumero()
	{
		return numero;
	}

	public int getSaldo()
	{
		return saldo;
	}

	public void setSaldo(int saldo)
	{
		this.saldo = saldo;
	}

	public Cliente getCliente()
	{
		return cliente;
	}
}
