package cafe.omada.client.command.commands;

import cafe.omada.client.Main;
import cafe.omada.client.command.Command;
import cafe.omada.client.util.ClientLogger;

import java.util.stream.Collectors;

public class HelpCmd extends Command {

    public HelpCmd() {
        super("Help", "Shows a list of commands", "help", "h");
    }

    @Override
    public void onCommand(String[] args, String command) {
        if (args.length == 0) {
            ClientLogger.info("Commands: " + Main.getInstance().getCommandManager().commands.stream()
                    .map(Command::getName).collect(Collectors.joining(", ")));
        } else {
            for (Command cmd : Main.getInstance().getCommandManager().commands) {
                if (cmd.getName().equalsIgnoreCase(args[0])) {
                    ClientLogger.info(cmd.getSyntax());
                    return;
                }
            }
            ClientLogger.error("Command not found.");
        }
    }
}
