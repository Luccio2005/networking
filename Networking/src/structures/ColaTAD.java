package structures;

public interface ColaTAD {
    void enqueue(Object e);
    Object dequeue();
    Object peek();
    boolean isEmpty();
    int size();
    void clear();
}
