package Priorityqueue;

public class UnorderedMaxPQ<Key extends Comparable<Key>> {
    private Key[] pq;
    private int N;

    @SuppressWarnings("unchecked")
    UnorderedMaxPQ(int capacity) {
        pq = (Key[]) new Comparable[capacity];

    }

    public boolean isEmpty() {
        return N == 0;
    }

    public void insert(Key s) {
        pq[N++] = s;
    }

    public Key delMax() {
        int max = 0;
        for (int i = 1; i < N; i++)
            if (less(max, i))
                max = i;
        exch(max, N - 1);
        return pq[--N];
    }

    private boolean less(int i, int j) {
        int cmp = pq[i].compareTo(pq[j]);
        if (cmp < 0)
            return true;
        return false;
    }

    private void exch(int i, int j) {
        Key temp = pq[i];
        pq[i] = pq[j];
        pq[j] = temp;
    }

}
