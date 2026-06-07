package org.ucm.tp1.logic;
import org.ucm.tp1.view.GamePrinter;
import org.ucm.tp1.view.IPrintable;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

import org.ucm.tp1.BuffyVampireSlayer;
import org.ucm.tp1.exceptions.CommandExecuteException;
import org.ucm.tp1.logic.gameObjects.BloodBank;
import org.ucm.tp1.logic.gameObjects.GameObject;
 import org.ucm.tp1.logic.gameObjects.Slayer;
import org.ucm.tp1.logic.gameObjects.Vampire;
import org.ucm.tp1.logic.gameObjects.NormalVampire;
import org.ucm.tp1.logic.gameObjects.Dracula;
import org.ucm.tp1.logic.gameObjects.ExplosiveVampire;
 
public class Game implements IPrintable 
{
	
	private Player jugador= new Player();
	private GameObjectBoard gameobjectBoard;
	private Level level;
	private Random rand;
	private GamePrinter printer;
	private int ciclos=0;
	private boolean exit=false;
	public static final String invalidPosition = String.format("Unvalid position");
    public static final String notEnoughCoindsMsg = String.format("Not enough coins");
    public static final String gameOverMsg = String.format("[Game over] ");
	public static final String draculaMsg = String.format("[ERROR]: Dracula is alive");
	public static final String failedtoMsg = String.format("[ERROR]: Failed to");
	public static final String draculaestavivoMsg = String.format("[ERROR]: Dracula is already on board");
	public static final String noquedanMsg = String.format("[ERROR]: No more remaining vampires left");
	public static final String incorrectNumberOfArgsMsg ="Incorrect number of arguments";

	public Game(Long seed, Level level)
	{
        this.level = level;
        this.init();
        rand = new Random(seed);
        printer = new GamePrinter( this, level.dim_x(), level.dim_y());
        gameobjectBoard = new GameObjectBoard(this, rand);
    }
	
	public void init()
	{
		NormalVampire.init(level.Vampirosxnivel());
	}
	
	public void addSlayer(int x,int y)// AÑADIMOS UN SLAYER A LA LISTA DE OBJETOS Y POR LO TANTO A LA PARTIDA
	{ 
		gameobjectBoard.addGeneral(new Slayer(x,y,3,this));
		this.buy(); // GASTA LAS MONEDAS QUE VALE EL SLAYER
	}
	
	public void addVampire(int x) 
	{ 
		if(NormalVampire.getnumerovampiros() > 0)  // SI QUEDAN VAMPIROS   
	    {
		if (rand.nextDouble() < level.frecuenciaAparicion()) // NUMERO RANDOM COMPARADO CON LA FRECUENCIA DE APARICION 
	       {
			int  y = this.buscary();
			
			if(cabe(x,y)==true) // SE COMPRUEBA QUE SE PUEDE COLOCAR 
			{
				gameobjectBoard.addGeneral(new Vampire(x,y,5,this));
			}  
	       }
	    }	
	}
	
	public void addBank(int x,int y,int coste)// AÑADIMOS UN BANCO A LA LISTA DE OBJETOS Y POR LO TANTO A LA PARTIDA
	{ 
		gameobjectBoard.addGeneral(new BloodBank(x,y,coste,this));
		this.comprarBank(coste);// COMPRAMOS CON LAS MONEDAS QUE TENEMOS EL BLOODBANK
	}
	
	public void lightAttack()
	{
		gameobjectBoard.lightAttack();
		this.buy(); // GASTAMOS LAS MONEDAS EN EL ATAQUE
	}
	public void garlicAttack()
	{
		gameobjectBoard.garlicAttack(this.valx());
		this.buyGarlic();
	}
	public void buy() // COMPRAMOS UN SLAYER O LIGHT ATTACK YA QUE VALEN LO MISMO
	{
		jugador.buy();
	}	
	
	public void buyGarlic() // PARA HACER EL CALCULO DE MONEDAS AL COMPRAR UN GARLIC ATTACK
	{
		jugador.buyGarlic();
	}
	
	public boolean puedePagar()
	{
		if(this.numMonedas()>=Slayer.costeSlayer()) // SI LAS MONEDAS QUE TENEMOS SON MAYORES AL VALOR DEL SLAYER
		{
			return true;
		}
		return false;
	}
	
	 public int buscary() // GENERAMOS UNA FILA RANDOM PARA NUESTRO VAMPIRO,DRACULA,EXP.VAMPIRO
	 {
		return rand.nextInt(valy());
	 }
	
	public void addDracula(int x) 
	{ 
		if(NormalVampire.getnumerovampiros() > 0 && !Dracula.getDraculalive()) //!draculaVivo // SI QUEDAN VAMPIROS Y DRACULA NO ESTA YA VIVO  
	    {
			if (rand.nextDouble() < level.frecuenciaAparicion()) // NUMERO RANDOM COMPARADO CON LA FRECUENCIA DE APARICION 
			{
				int  y = this.buscary();
			
				if(cabe(x,y)==true) // SE COMPRUEBA QUE SE PUEDE COLOCAR 
				{
					gameobjectBoard.addGeneral(new Dracula(x,y,5,this));
					
				}
	       }
	    }	
	}
	
	public void addExplosiveVampire(int x)
	{ 
		if(NormalVampire.getnumerovampiros() > 0)  // SI QUEDAN VAMPIROS   
	    {
			if (rand.nextDouble() < level.frecuenciaAparicion()) // NUMERO RANDOM COMPARADO CON LA FRECUENCIA DE APARICION 
			{
				int  y = this.buscary();
		
				if(cabe(x,y)==true) // SE COMPRUEBA QUE SE PUEDE COLOCAR 
				{
					gameobjectBoard.addGeneral(new ExplosiveVampire(x,y,5,this));	
				}	   
			}
	    }	
	}
	
	public void walk()
	{
		gameobjectBoard.walk();
	}
	
	public void clean() // LIMPIA EL TABLERO
	{
		gameobjectBoard.clean();
	}
	
	public void attack() 
	{
		gameobjectBoard.attack();
	}
	
	public boolean puedePoner(int x,int y) // COMPROBAMOS SI SE PUEDE COLOCAR UN SLAYER O APARECER UN VAMPIRO
	{ 
		boolean puede=false;
			
		if(( x != valx()-1 ) && this.existeCasilla(x, y) && (this.cabe(x,y))) 
			{ 
				puede=true;
			}
		return puede;
	}
	
	public boolean puedePonerVampiro(int x,int y) // COMPROBAMOS SI SE PUEDE COLOCAR UN SLAYER O APARECER UN VAMPIRO
	{ 
		boolean puede=false;
			
		if(this.existeCasilla(x, y) && (this.cabe(x,y))) 
		{ 
			puede=true;
		}
			 return puede;
	}
	
	public boolean cabe(int x,int y)// OBSERVAMOS SI HAY UN ELEMENTO
	{ 
		if(gameobjectBoard.thereisObject(x, y)) // FUNCION QUE VE SI HAY UN OBJETO EN ESA POSICION
		{
			return false;
		}
			else
			{
				return true;	
			}
	}
	
	public boolean existeCasilla(int x,int y) // PARA SABER SI LA CASILLA ESTA PERMITIDA 
	{
		if( x < valx() && y < valy() && x >= 0 && y >= 0) // SI ESTA EN LOS LIMITES
		{
			return true;
		}
			else
			{
				return false;
			}
	}
	
	public String winnerSign() // PARA LOS MENSAJES DE FIN DE PARTIDA
	{
		if(  this.winVamps() == true )
		{
			return "Vampires win!";
		}
		else if(this.winSlayers() == true )
		{
			return "Player wins";
		}
		else
		{
			return "Nobody wins...";
		}
	}

	public String getInfo() // MOSTRAMOS LOS DATOS
	{
		String draculaInfo;
		if(Dracula.getDraculalive()==true)
		{
			draculaInfo="Dracula is alive\n";
		}
		else
		{
			draculaInfo="";
		}
		 return( "Number of cycles: " + ciclos + "\n" + 
	             "Coins: " + this.numMonedas() + "\n" + 
	             "Remaining vampires: " + NormalVampire.getnumerovampiros() + "\n" + 
	             "Vampires on the board: "+NormalVampire.getvampirosentablero()+"\n"+draculaInfo); 		
	}
	
	public int valx() // TAMAÑO DEL TABLERO 
	{
		return level.dim_x(); 
	}
		
	public int valy() // TAMAÑO DEL TABLERO
	{
		return level.dim_y();
	}
	
	public GameObject objectInsite(int x, int y)
    {
        return gameobjectBoard.objectInsite(x, y);
    }
	
	public void reiniciar() // PARA REINICIAR LA PARTIDA
	{ 
		gameobjectBoard= new GameObjectBoard(this,rand);
		jugador=new Player();
		ciclos=0;
		this.init();
	}
	
	public void update()  // REFRESCAMOS EL TABLERO Y VEMOS SI RECIBE MONEDAS
	{
		double x = rand.nextFloat();
	    if (x > 0.5)  // SI EL NUMERO GENERADO ES MAYOR QUE 0,5 GANAREMOS MONEDAS
	    {
	        jugador.DarDinero();
	    }
	    this.walk();
	    this.attack();
	    this.addVampire(this.valx()-1);
	    this.addDracula(this.valx()-1);
	    this.addExplosiveVampire(this.valx()-1);  
	    this.clean();
	    ciclos=ciclos+1;
	}		
	
	public int numMonedas() // PARA MOSTRAR LAS MONEDAS
	{
		return jugador.dinero();	
	}

	public String getPositionToString(int x, int y) // PARA PINTAR 
	{  	
	  if(!gameobjectBoard.thereisObject(x,y))
	  {
		    return "";
	  } 
	  return gameobjectBoard.siteToString(x, y);	               
	}
	
	public String toString()
	{
		return printer.toString();
	}
	
	public boolean isFinished()  // FUNCION CON LA QUE COMPROBAMOS SI EL JUEGO ESTA ACABADO
	{ 
		if ((exit)) // LLAMAMOS A LA FUNCION EXIT
		{
			return true;
		}
			if(winVamps()==true) // SI LA VICTORIA DE LOS VAMPIROS OCURRE
			{
				 ciclos--;
				 return true;
			}
				if(winSlayers()==true) // SI LA VICTORIA DE LOS SLAYERS OCURRE
				{
					ciclos--;
					return true;
				}
			return false;
	}
	
	public boolean winSlayers() // GANAN LOS SLAYERS
	{
		if(NormalVampire.getvampirosentablero() == 0 && NormalVampire.getnumerovampiros() == 0) // TODOS LOS VAMPIROS ELIMINADOS
		{
			return true;
		}
		return false;
	}
	
	public boolean winVamps() // GANAN LOS VAMPIROS
	{
		return NormalVampire.hanllegado();
	}
		
	public void exit() // FUNCION BOOLEANA PARA SALIR 
	{
		exit=true;
	}
	
	
	public void superCoins()		//FUNCIONES DE MONEDAS
	{
		jugador.superCoins();
	}
	
	public void darMonedas(int valor)
	{
		jugador.darMonedas(valor);
	}
	
	public void comprarBank(int valor)
	{
		jugador.comprarBank(valor);
	}
	
	public boolean puedePagarGarlic()	
	{
		return jugador.puedepagarGarlic();
	}
	
	public boolean puedePagarBank(int donecoins)
	{
		return jugador.puedePagarBank(donecoins);
	}
	
	public String serializeCommand() 
    {
        String info = ("Cycles: " + ciclos                                      + "\n" + 
                          "Coins: " + this.numMonedas()                            + "\n" + 
                          "Level: " + level.name()                                     + "\n" +
                       "Remaining Vampires: " +NormalVampire.getnumerovampiros()    + "\n" +
                       "Vampires on Board: " + NormalVampire.getvampirosentablero() + "\n" + "\n" +
                       "Game Object List: "                                      + "\n" +
                       gameobjectBoard.boardToString() );

    return info;

    }
			// CONJUNTO DE FUNCIONES EXECUTE DE LOS COMMANDS,REALIZADOS EN EL GAME PARA EVITAR DEMASIADAS LLAMADAS EN EL COMMAND AL GAME
	
	public boolean executeAddBloodBank(int donecoins,int x,int y)throws CommandExecuteException
    {
		boolean puede=false;
	    if( puedePoner(x, y) && puedePagarBank(donecoins)) // VE SI PUEDE COLOCAR Y SI DISPONE DE DINERO PARA COLOCAR EL BANK
	    {
	    		addBank(x,y,donecoins);
	    		update();
	    		puede=true;
	   	}
	    	else if(!puedePoner(x,y))
	    	{
	    		System.out.println(invalidPosition);
	    	}
	    		else
	    		{
	    			System.out.println(notEnoughCoindsMsg);
	    		}
	        return puede;
    }
	 
	public boolean executeAdd(int x,int y)throws CommandExecuteException
	{
		boolean puede=false;
		if(puedePoner(x, y) && (puedePagar() ) ) // VE SI PUEDE COLOCAR Y SI DISPONE DE DINERO PARA COLOCAR EL SLAYER
	   	{
	    		addSlayer(x,y);
	    		update(); // ACTUALIZAMOS EL JUEGO
	    		puede=true;
	   	}
			else if(!puedePoner(x,y))
	    	{
	    		System.out.println("[ERROR]: Position ("+x+", "+y+"): " +invalidPosition);
	    		System.out.println(failedtoMsg +" add slayer"+"\n");
	    	}
			else
			{
	    		System.out.println("[ERROR]: Defender cost is "+ Slayer.costeSlayer()+": "+ notEnoughCoindsMsg);
	    		System.out.println(failedtoMsg+" add slayer"+"\n");	
	    	}
	        return puede;
	}
	
	public boolean executeAddVampire(int x,int y,String clase)throws CommandExecuteException
    {
		boolean puede=false;
	        
	   	if( puedePonerVampiro(x, y)&&NormalVampire.getnumerovampiros()>0)
	   	{
	   		if(clase.equalsIgnoreCase("d")&&Dracula.getDraculalive()==true)//estadoDracula()
	    	{
	    		System.out.println(draculaestavivoMsg);
	    		System.out.println(failedtoMsg+ " add this vampire"+"\n");
	    	}
	    	else 
	    	{
	    		if(clase.equalsIgnoreCase("v"))
	    		{
	    			gameobjectBoard.addGeneral(new Vampire(x,y,5,this));
	    		}
	    		
	    		else if(clase.equalsIgnoreCase("d"))
	    		{
	    			gameobjectBoard.addGeneral(new Dracula(x,y,5,this));

	    		}
	    		else
	    		{
	    			gameobjectBoard.addGeneral(new ExplosiveVampire(x,y,5,this));
	    		}
	    		puede=true;
	    	}
	    }
	   	else if(!puedePonerVampiro(x,y))
	   		{
	    		System.out.println("[ERROR]: Position ("+ x +", "+ y +"): " +invalidPosition);
	    		System.out.println(failedtoMsg+" add this vampire"+"\n");
	    	}
	   	else if(NormalVampire.getnumerovampiros()<=0)
	   	{
	    		System.out.println(noquedanMsg);
	    		System.out.println(failedtoMsg+" add this vampire"+"\n");
	   	}
	   		else
	    	{
	    		System.out.println(notEnoughCoindsMsg);
	    	}
	        return puede;
    }
	
	public boolean executeGarlicPush()throws CommandExecuteException
    {
		if(puedePagarGarlic())
	   	{
			garlicAttack();
	         update();
	   	}
			else
			{
	    		System.out.println("[ERROR]: Garlic Push cost is 10: " +notEnoughCoindsMsg);
	    		System.out.println(failedtoMsg+" garlic push"+"\n");
	    	}
	        return true; 
    }
	  
	public boolean executeLightFlash()throws CommandExecuteException
	{
		if(puedePagar())
	   	{
			lightAttack();
	      	update();
	   		return true;
	   	}
	    else
	   	{
	   		System.out.println("[ERROR]: Light Flash cost is 50: " + notEnoughCoindsMsg);
	   		System.out.println(failedtoMsg+" light flash"+"\n");
	   	}
	        return false; 
	}
	    
}
	

