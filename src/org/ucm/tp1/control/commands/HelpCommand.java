package org.ucm.tp1.control.commands;

import org.ucm.tp1.logic.Game;
import org.ucm.tp1.exceptions.CommandParseException;
import org.ucm.tp1.exceptions.CommandExecuteException;
public class HelpCommand extends Command
{
    public HelpCommand()
    {
        super("help", "h", "[h]elp", "show this help");
    }
    
    public Command parse(String[] commandWords)throws CommandParseException
    {
        return parseNoParamsCommand(commandWords);
    }

    public boolean execute(Game game)throws CommandExecuteException
    {
    	String helpls="Available commands:\n";
    	System.out.println(helpls+CommandGenerator.commandHelp());
        return false;
    }
}