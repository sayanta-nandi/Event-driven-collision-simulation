import Functions.ElementaryFunctions;

public class QuickSort{
    
    @SuppressWarnings("rawtypes")
    public static void sort(Comparable []a){
        //suffle
        sort(a, 0, a.length);
    }
    @SuppressWarnings("rawtypes")
    private static void sort(Comparable []a, int lo,int hi){
        if(hi <= lo) return;
        int j = ElementaryFunctions.partition(a, lo, hi);
        sort(a,lo,j-1);
        sort(a,j+1,hi);
    }
}