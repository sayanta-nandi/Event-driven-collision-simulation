import Functions.ElementaryFunctions;

public class ThreeWayQuickSort{
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static void sort(Comparable []a, int lo,int hi){
        if(hi <= lo) return;
        int it = lo, gt = hi;
        Comparable v = a[lo];
        int i = lo;
        while(i <= gt){
            int cmp = a[i].compareTo(v);
            if(cmp < 0) ElementaryFunctions.exch(a, it++, i++);
            else if(cmp > 0) ElementaryFunctions.exch(a, i, gt--);
            else i++;
        }
        sort(a, lo, it-1);
        sort(a, gt+1, hi);
    }
}
