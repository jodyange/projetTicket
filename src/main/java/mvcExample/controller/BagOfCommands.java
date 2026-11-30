
package mvcExample.controller;

import java.util.LinkedList;
import java.util.Queue;

public class BagOfCommands {

    private final Queue<Command> commands = new LinkedList<>();

    public void addCommand(Command command) {
        commands.add(command);
    }

    public Command getNextCommand() {
        return commands.poll();
    }

    public boolean isEmpty() {
        return commands.isEmpty();
    }
}
