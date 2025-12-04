package work5.task2;

/**
 * Main entry point for the HTTP Queue application (Task 2).
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 2: HTTP QUEUE / COMMAND PATTERN ===");
        RequestQueue queue = new RequestQueue();
        RequestManager manager = new RequestManager();

        HttpRequest r1 = new HttpRequest(1, "/api/users", "GET", 1);
        HttpRequest r2 = new HttpRequest(2, "/api/login", "POST", 5);
        HttpRequest r3 = new HttpRequest(3, "/api/data", "GET", 2);

        System.out.println("--- 1. Populating Queue ---");
        manager.executeCommand(new AddRequestCommand(queue, r1));
        manager.executeCommand(new AddRequestCommand(queue, r2));
        manager.executeCommand(new AddRequestCommand(queue, r3));
        queue.printQueue();

        System.out.println("\n--- 2. Changing Priority (r1: 1 -> 10) ---");
        manager.executeCommand(new ChangePriorityCommand(queue, r1, 10));
        queue.printQueue();

        System.out.println("\n--- 3. Removing Request (r2) ---");
        manager.executeCommand(new RemoveRequestCommand(queue, r2));
        queue.printQueue();

        System.out.println("\n--- 4. Undo (Cancel Removal) ---");
        manager.undoLastCommand();
        queue.printQueue();

        System.out.println("\n--- 5. Undo (Cancel Priority Change) ---");
        manager.undoLastCommand();
        queue.printQueue();
    }
}