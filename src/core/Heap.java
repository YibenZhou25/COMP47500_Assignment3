package core;

public interface Heap<E> {
    void insert(E item);
    E extractMax();
    E peek();
    int size();
    boolean isEmpty();
    void clear();
}
