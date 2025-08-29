import Functions.ElementaryFunctions;

public class QuickSelect{

    @SuppressWarnings("rawtypes")
    public static Comparable select(Comparable[] a,int k){
        //shuffle
        int lo = 0, hi= a.length-1;
        while(hi > lo){
            int j = ElementaryFunctions.partition(a, lo, hi);
            if(j == k) return a[k];
            else if(j<k) lo = j+1;
            else hi = j-1;
        }
        return a[k];
    }
}