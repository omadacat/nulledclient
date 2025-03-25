package cafe.omada.client.command.commands;

import cafe.omada.client.command.Command;

public class ExampleCmd extends Command {

    public ExampleCmd() {
        super("Example", "Example command.", "example", "e");
    }


    @Override
    public void onCommand(String[] args, String command) {
        /* Command code here. */
    }
}
