package es.studium.PracticaTema2;

public class TestBanco
{
	public static void main(String[] args)
	{
		/* Antonio y Beatriz se hacen clientes del banco */
		Cliente antonio = new Cliente("123456789Z", "Antonio Alonso", "Av. Pueblo Saharaui, s/n");
		Cliente beatriz = new Cliente("987654321A", "Beatriz Benítez", "Calle Sol, 4");
		Cuenta cuentaAntonio = new Cuenta(48151, antonio);
		Cuenta cuentaBeatriz = new Cuenta(62342, beatriz);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Beatriz presta 50€ a Antonio */
		cuentaBeatriz.transferir(cuentaAntonio, 50);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Antonio gana 100€ en una rifa y Beatriz paga 30€ a hacienda */
		cuentaAntonio.ingresar(100);
		cuentaBeatriz.retirar(30);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);

		/* Antonio devuelve los 50€ a Beatriz */
		cuentaAntonio.transferir(cuentaBeatriz, 50);
		mostrarSaldos(cuentaAntonio, cuentaBeatriz);
	}

	private static void mostrarSaldos(Cuenta primera, Cuenta segunda)
	{
		primera.mostrarSaldo();
		segunda.mostrarSaldo();
	}
}