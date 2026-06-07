package org.ucm.tp1.control.commands;

import org.ucm.tp1.control.Controller;
import org.ucm.tp1.exceptions.CommandParseException;
public class CommandGenerator {
	private static Command[] availableCommands = 
		{
			new AddCommand(),              // TODOS LOS DIFERENTES COMMANDS QUE SERAN USADOS
			new HelpCommand(),
			new ResetCommand(),
			new ExitCommand(),
			new UpdateCommand(),
			new GarlicPushCommand(),
			new LightFlashCommand(),
			new AddBloodBankCommand(),
			new SuperCoinsCommand (),
			new AddVampireCommand(),
			new SaveCommand(),
			new SerializeCommand()
		};

	public static String commandHelp()
	{	
		String helpls = "";
		for(Command c:availableCommands)
		{
		helpls=helpls+c.helpText(); // MOSTRAMOS EL MENSAJE DE AYUDA MAS LOS DATOS DE CADA COMANDO
		}
	
		return helpls;
	}
	
	public static Command parse(String[] parameters) throws CommandParseException
	{
	    for(Command c: availableCommands)
	    {
	        Command parsedC = c.parse(parameters);
	        if(parsedC != null) return parsedC;
	    }
	    throw new CommandParseException("[ERROR]: "+ Controller.unknownCommandMsg);
	}
}

	