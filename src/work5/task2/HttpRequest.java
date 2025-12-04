package work5.task2;

/**
 * Represents an HTTP request entity.
 */
public class HttpRequest {
    private String url;
    private String method;
    private int priority;
    private int id;

    public HttpRequest(int id, String url, String method, int priority) {
        this.id = id;
        this.url = url;
        this.method = method;
        this.priority = priority;
    }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "Req[ID=" + id + ", " + method + " " + url + ", Prio=" + priority + "]";
    }
}