package work5.task2;

import java.util.ArrayList;
import java.util.List;

/**
 * The Receiver class.
 * Manages the actual list of HTTP requests.
 */
public class RequestQueue {
    private List<HttpRequest> queue = new ArrayList<>();

    public void addRequest(HttpRequest req) {
        queue.add(req);
        queue.sort((r1, r2) -> Integer.compare(r2.getPriority(), r1.getPriority()));
        System.out.println("Receiver: Added request " + req.getId());
    }

    public void removeRequest(HttpRequest req) {
        if (queue.remove(req)) {
            System.out.println("Receiver: Removed request " + req.getId());
        }
    }

    public void changePriority(HttpRequest req, int newPriority) {
        req.setPriority(newPriority);
        queue.sort((r1, r2) -> Integer.compare(r2.getPriority(), r1.getPriority()));
        System.out.println("Receiver: Priority of request " + req.getId() + " changed to " + newPriority);
    }

    public void printQueue() {
        System.out.println("Current Queue: " + queue);
    }
}