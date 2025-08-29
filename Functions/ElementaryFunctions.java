package Functions;

public class ElementaryFunctions {
    @SuppressWarnings("rawtypes")
    public static void exch(Comparable a[], int i, int j) {
        Comparable temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static boolean less(Comparable[] a, int i, int j) {
        return a[i].compareTo(a[j]) < 0;
    }

    @SuppressWarnings("rawtypes")
    public static int partition(Comparable[] a, int lo, int hi) {
        int i = lo, j = hi + 1;
        while (true) {
            while (less(a, ++i, lo))
                if (i == hi)
                    break;

            while (less(a, lo, --j))
                if (j == lo)
                    break;

            if (i >= j)
                break;
            exch(a, i, j);
        }

        exch(a, lo, j);
        return j;
    }
    @SuppressWarnings("rawtypes")
    public static void sink(Comparable[] pq, int k, int N) {
        while (2 * k <= N) {
            int j = 2 * k;
            if (j < N && less(pq, j, j + 1))
                j++;
            if (!less(pq, k, j))
                break;
            exch(pq, k, j);
            k = j;
        }
    }
}