package work5.task2;

/**
 * Concrete Command to change the priority of a request.
 */
public class ChangePriorityCommand implements Command {
    private RequestQueue queue;
    private HttpRequest request;
    private int newPriority;
    private int oldPriority;

    public ChangePriorityCommand(RequestQueue queue, HttpRequest request, int newPriority) {
        this.queue = queue;
        this.request = request;
        this.newPriority = newPriority;
        this.oldPriority = request.getPriority();
    }

    @Override
    public void execute() {
        oldPriority = request.getPriority();
        queue.changePriority(request, newPriority);
    }

    @Override
    public void undo() {
        queue.changePriority(request, oldPriority);
        System.out.println(">>> Undo: Priority of request " + request.getId() + " restored to " + oldPriority);
    }
}