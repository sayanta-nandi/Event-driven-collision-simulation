import Functions.ElementaryFunctions;
public class Heap {
    @SuppressWarnings("rawtypes")
    public static void sort(Comparable[] pq) {
        int N = pq.length;
        for (int k = N / 2; k >= 1; k--)
            ElementaryFunctions.sink(pq, k, N);
        while (N > 1) {
            ElementaryFunctions.exch(pq, 1, N--);
            ElementaryFunctions.sink(pq, 1, N);
        }
    }
}
