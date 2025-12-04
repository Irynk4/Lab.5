package work5.task2;

import java.util.Stack;

/**
 * The Invoker class.
 * Manages command execution and the history stack.
 */
public class RequestManager {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command cmd) {
        cmd.execute();
        history.push(cmd);
    }

    public void undoLastCommand() {
        if (!history.isEmpty()) {
            Command cmd = history.pop();
            cmd.undo();
        } else {
            System.out.println("History is empty.");
        }
    }
}