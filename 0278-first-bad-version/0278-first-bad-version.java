public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       int lowe = 1, hi = n;
       while (lowe < hi){
        int mid = (lowe + hi) >>> 1;
        if(isBadVersion(mid))
        hi = mid;
        else 
        lowe = mid + 1;
       } 
       return lowe;
    }
}