package structures;

public interface PilaTAD {
    void push(Object e);
    Object pop();
    Object peek();
    boolean isEmpty();
    int size();
    void clear();
}