package org.ucm.tp1.control;

	import java.util.Scanner;

	import org.ucm.tp1.control.commands.Command;
	import org.ucm.tp1.control.commands.CommandGenerator;
	import org.ucm.tp1.exceptions.GameException;
	import org.ucm.tp1.logic.Game;

	// ISMAEL BARAHONA CANOVAS PARTE 3
	
	public class Controller {
		
		public final String prompt = "Command > ";
		
		public static final String unknownCommandMsg ="[ERROR]: Unknown command";

	    private Game game;
	    private Scanner scanner;
	    
	    public Controller(Game game, Scanner scanner) {
		    this.game = game;
		    	this.scanner = scanner;
	    }
	    
	    public void  printGame() {
	   	 System.out.println(game);
	   }
	    
	    public void run() {
			boolean refreshDisplay = true;
			
			while (!game.isFinished()){
		    		
	        if (refreshDisplay) printGame();
	        refreshDisplay = false;
	        		 
			System.out.println(prompt);	
			String s = scanner.nextLine();
			String[] parameters = s.toLowerCase().trim().split(" ");
			
			System.out.println("[DEBUG] Executing: " + s);
			
			
			try {
				Command command = CommandGenerator.parse(parameters); 
				refreshDisplay = command.execute(game);
				}
			catch(GameException e) 
			{
				System.out.println(e.showException()+"\n");
			}
	
			
		}
		    
	        if (refreshDisplay) printGame();
	    	System.out.println ("[GAME OVER] " + game.winnerSign());

	    }

	}



