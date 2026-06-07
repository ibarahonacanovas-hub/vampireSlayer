package org.ucm.tp1.control.commands;
	
import org.ucm.tp1.logic.Game;
	import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.GameException;
import org.ucm.tp1.exceptions.CommandExecuteException;

public abstract class Command
{
	protected final String name;
	protected final String shortcut;
	private final String details; 
	private final String help;
		  
	public Command(String name,  String shortcut, String details, String help)
	{    
		this.name = name;
	    this.shortcut = shortcut;
	    this.details = details;
	    this.help = help;
	}
	
	public abstract boolean execute(Game game) throws CommandExecuteException, GameException;
		  
	public abstract Command parse(String[] commandWords) throws CommandParseException;
		  
		  protected boolean matchCommandName(String name) 
		  {
			    return this.shortcut.equalsIgnoreCase(name) || this.name.equalsIgnoreCase(name);
		  }
		  		  
		  protected Command parseNoParamsCommand(String[] words) throws CommandParseException
		  {
			  if (matchCommandName(words[0]))
			  {
				  if (words.length == 1)  // SI EL NUMERO DE ELEMENTOS ES DISTINTO DE 1 DARA ERROR 
				  {
					  return this;
				  }
				  else
				  {
					  throw new CommandParseException("[ERROR]: Command " + name + " :" + Game.incorrectNumberOfArgsMsg);
				  }
			  }
			  return null;			
		  }
		  
		  protected Command parse2ParamsCommand(String[] words) throws CommandParseException
		  {
			  if (matchCommandName(words[0]))
			  {
				  if (words.length == 2)  // SI EL NUMERO DE ELEMENTOS ES DISTINTO DE 2 DARA ERROR 
				  {
					  return this;
				  }
				  else
				  {
					  throw new CommandParseException("[ERROR]: Command " + name + " :" + Game.incorrectNumberOfArgsMsg);
				  }
			  }
			  return null;			
		  }

		  protected Command parseSiParamsCommand(String[] words) throws CommandParseException
		  {
			 
			  if (matchCommandName(words[0])) 
			  {
				  
				  if (words.length == 3) // SI INTRODUCE UN NUMERO DISTINTO DE 3 ELEMENTOS DARA ERROR
				  {
					  return this;
				  }
				  else
				  {
					  throw new CommandParseException("[ERROR]: "+Game.incorrectNumberOfArgsMsg + " for " + name + " command: "+details );
				  }
			  }
			  return null;
		  }
		  
		  protected Command parseBankParamsCommand(String[] words) throws CommandParseException
		  {
				if (matchCommandName(words[0])) 
				{
					if (words.length == 4) // SI INTRODUCE UN NUMERO DISTINTO DE 4 ELEMENTOS DARA ERROR
					{
						return this;
					}
					 else
					  {
						  throw new CommandParseException("[ERROR]: Command " + name + " :" + Game.incorrectNumberOfArgsMsg);
					  }
				}
				return null;
		  }
		  
		 
		  public String helpText() // TEXTO QUE SALDRA CUANDO LE DEMOS A HELP
		  {
			  String helpInfo = details + ": " + help + "\n";
			  
			  return helpInfo;
		  }
}


