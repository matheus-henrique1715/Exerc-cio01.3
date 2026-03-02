package controller;
public class Operacao {
	public Operacao()
	{
		super();
	}
	public int digitos(int n, int cont)
	{
		if (n / 10 > 0)
		{
			return digitos(n /10, cont + 1); //chamada de passo
		}
		else //condicao de parada
		{
			return cont;
		}
	}
}
