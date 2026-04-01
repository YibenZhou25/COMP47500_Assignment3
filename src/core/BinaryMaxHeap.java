package core;

import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;

/**
 * Generic array-based binary max heap.
 * Parent index = (i - 1) / 2
 * Left child = 2 * i + 1
 * Right child = 2 * i + 2
 *
 * Insert: O(log n)
 * Extract max: O(log n)
 * Peek: O(1)
 */
public class BinaryMaxHeap<E> implements Heap<E> {

    private Object[] elements;
    private int size;
    private final Comparator<E> comparator;

    public BinaryMaxHeap(Comparator<E> comparator, int initialCapacity) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator must not be null.");
        }
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity must be greater than zero.");
        }

        this.comparator = comparator;
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }

    @Override
    public void insert(E item) {
        if (item == null) {
            throw new IllegalArgumentException("Null values are not allowed in the heap.");
        }

        ensureCapacity();
        elements[size] = item;
        siftUp(size);
        size++;
    }

    @Override
    public E extractMax() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        E max = elementAt(0);
        elements[0] = elements[size - 1];
        elements[size - 1] = null;
        size--;

        if (!isEmpty()) {
            siftDown(0);
        }

        return max;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return elementAt(0);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
    }

    public int capacity() {
        return elements.length;
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
    }

    private void siftUp(int index) {
        int child = index;

        while (child > 0) {
            int parent = (child - 1) / 2;

            E childValue = elementAt(child);
            E parentValue = elementAt(parent);

            if (comparator.compare(childValue, parentValue) > 0) {
                swap(child, parent);
                child = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int parent = index;

        while (true) {
            int left = 2 * parent + 1;
            int right = 2 * parent + 2;
            int largest = parent;

            if (left < size && comparator.compare(elementAt(left), elementAt(largest)) > 0) {
                largest = left;
            }

            if (right < size && comparator.compare(elementAt(right), elementAt(largest)) > 0) {
                largest = right;
            }

            if (largest != parent) {
                swap(parent, largest);
                parent = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        Object temp = elements[i];
        elements[i] = elements[j];
        elements[j] = temp;
    }

    @SuppressWarnings("unchecked")
    private E elementAt(int index) {
        return (E) elements[index];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("BinaryMaxHeap[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}