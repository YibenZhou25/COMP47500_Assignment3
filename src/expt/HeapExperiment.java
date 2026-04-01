package expt;

import core.BinaryMaxHeap;

import java.util.Comparator;
import java.util.Random;

/**
 * Experiments for heap performance.
 *
 * Measures:
 * 1. Insertion time
 * 2. Extract-max time
 * 3. Effect of initial capacity tuning
 */
public class HeapExperiment {

    private static final Random RANDOM = new Random(42);

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000, 50000, 100000};

        System.out.println("=== Experiment 1: Insert Performance ===");
        for (int n : sizes) {
            long time = measureInsertionTime(n, 16);
            System.out.printf("n=%d, insert time=%d ns%n", n, time);
        }

        System.out.println();
        System.out.println("=== Experiment 2: Extract-Max Performance ===");
        for (int n : sizes) {
            long time = measureExtractionTime(n, 16);
            System.out.printf("n=%d, extract time=%d ns%n", n, time);
        }

        System.out.println();
        System.out.println("=== Experiment 3: Capacity Tuning ===");
        int n = 100000;
        long smallCapacity = measureInsertionTime(n, 16);
        long tunedCapacity = measureInsertionTime(n, n);
        System.out.printf("n=%d, initialCapacity=16, insert time=%d ns%n", n, smallCapacity);
        System.out.printf("n=%d, initialCapacity=%d, insert time=%d ns%n", n, n, tunedCapacity);
    }

    private static long measureInsertionTime(int n, int initialCapacity) {
        BinaryMaxHeap<Integer> heap =
                new BinaryMaxHeap<Integer>(
                        new Comparator<Integer>() {
                            @Override
                            public int compare(Integer a, Integer b) {
                                return a.compareTo(b);
                            }
                        },
                        initialCapacity
                );

        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            heap.insert(RANDOM.nextInt());
        }
        long end = System.nanoTime();

        return end - start;
    }

    private static long measureExtractionTime(int n, int initialCapacity) {
        BinaryMaxHeap<Integer> heap =
                new BinaryMaxHeap<Integer>(
                        new Comparator<Integer>() {
                            @Override
                            public int compare(Integer a, Integer b) {
                                return a.compareTo(b);
                            }
                        },
                        initialCapacity
                );

        for (int i = 0; i < n; i++) {
            heap.insert(RANDOM.nextInt());
        }

        long start = System.nanoTime();
        while (!heap.isEmpty()) {
            heap.extractMax();
        }
        long end = System.nanoTime();

        return end - start;
    }
}