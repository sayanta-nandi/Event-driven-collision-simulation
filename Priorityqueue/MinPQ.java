/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

package Priorityqueue;

public class MinPQ<Key extends Comparable<Key>> {
    private Key[] pq;
    private int N;

    @SuppressWarnings("unchecked")
    public MinPQ(int capacity) {
        pq = (Key[]) new Comparable[capacity + 1];

    }

    public boolean isEmpty() {
        return N == 0;
    }

    public void insert(Key s) {
        pq[++N] = s;
        swim(N);
    }

    public Key delMin() {
        Key max = pq[1];
        exch(1, N--);
        sink(1);
        pq[N + 1] = null;
        return max;
    }

    private boolean greater(int i, int j) {
        return pq[i].compareTo(pq[j]) > 0;
    }

    private void exch(int i, int j) {
        Key temp = pq[i];
        pq[i] = pq[j];
        pq[j] = temp;
    }

    private void swim(int k) {
        while (k > 1 && greater(k / 2, k)) {
            exch(k, k / 2);
            k = k / 2;
        }
    }

    private void sink(int k) {
        while (2 * k <= N) {
            int j = 2 * k;
            if (j < N && greater(j, j + 1))
                j++;
            if (!greater(k, j))
                break;
            exch(k, j);
            k = j;
        }
    }
}
