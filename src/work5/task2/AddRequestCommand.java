package work5.task2;

/**
 * Concrete Command to add a request to the queue.
 */
public class AddRequestCommand implements Command {
    private RequestQueue queue;
    private HttpRequest request;

    public AddRequestCommand(RequestQueue queue, HttpRequest request) {
        this.queue = queue;
        this.request = request;
    }

    @Override
    public void execute() {
        queue.addRequest(request);
    }

    @Override
    public void undo() {
        queue.removeRequest(request);
    }
}