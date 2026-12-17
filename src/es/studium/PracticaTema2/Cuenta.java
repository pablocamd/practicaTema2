package es.studium.PracticaTema2;

public class Cuenta
{
	private static final int SALDO_INICIAL = 100;

	private int numero;
	private int saldo;
	private Cliente cliente;

	public Cuenta(int numero, Cliente cliente)
	{
		this.numero = numero;
		this.saldo = SALDO_INICIAL;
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

	public Cliente getCliente()
	{
		return cliente;
	}

	public void ingresar(int cantidad)
	{
		saldo += cantidad;
	}

	public void retirar(int cantidad)
	{
		saldo -= cantidad;
	}

	public void transferir(Cuenta destino, int cantidad)
	{
		retirar(cantidad);
		destino.ingresar(cantidad);
	}

	public void mostrarSaldo()
	{
		System.out.println("La cuenta de " + cliente.getNombre() + " tiene " + saldo + " euros.");
	}
}