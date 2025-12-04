package work5.task2;

/**
 * Concrete Command to remove a request from the queue.
 */
public class RemoveRequestCommand implements Command {
    private RequestQueue queue;
    private HttpRequest request;

    public RemoveRequestCommand(RequestQueue queue, HttpRequest request) {
        this.queue = queue;
        this.request = request;
    }

    @Override
    public void execute() {
        queue.removeRequest(request);
    }

    @Override
    public void undo() {
        queue.addRequest(request);
        System.out.println(">>> Undo: Request " + request.getId() + " restored to queue.");
    }
}