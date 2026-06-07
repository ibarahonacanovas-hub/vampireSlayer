package org.ucm.tp1.logic;

public class Player 
{
	private int numMonedas; // MONEDAS DEL JUGADOR
	private int precioGarlic;
	private int muchadinero;
	public Player()
	{
		this.numMonedas=50;
		this.precioGarlic=10;
		this.muchadinero=1000;
	}
	public void buy() //TE QUITAN 50 POR COMPRAR
	{
		numMonedas-=50;
	}
	
	public void DarDinero() // TE DAN 10 MONEDAS 
	{
		numMonedas=numMonedas+10;
	}
	
	public int dinero() //PARA USAR EL NUMERO DE MONEDAS
	{		
		return numMonedas;
	}
	
	public void superCoins() // PARA AUMENTAR EL DINERO GRACIAS AL COMMAND DE SUPERCOINS
	{
		numMonedas+=muchadinero;
	}
	public void darMonedas(int valor)
	{
		 numMonedas+=valor;
	}
	public void comprarBank(int valor) // QUITAMOS LAS MONEDAS QUE NOS HEMOS DEJADO EN COMPRAR EL BANCO
	{
		numMonedas-=valor;
	}
	public boolean puedepagarGarlic()// VEMOS SI DISPONE EL JUGADOR DE DINERO PARA PAGAR UN GARLIC ATTACK
	{
		return(numMonedas>=10);
	}
	public void buyGarlic()// QUITAMOS EL PRECIO QUE VALGA EL GARLIC ATTACK
	{
		numMonedas-=precioGarlic;
	}
	public boolean puedePagarBank(int donecoins) // VEMOS SI POSEE EL JUGADOR DINERO SUFICIENTE PARA PAGAR EL BANCO
	{
		return (numMonedas >= donecoins);
	}
}
