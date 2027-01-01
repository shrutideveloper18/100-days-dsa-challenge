/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low=0;
        int high=n;
        int ans=0;
        while(low<=high){
            int guess=low+(high-low)/2;
            boolean a=isBadVersion(guess);
            if(a==false){
                low=guess+1;
            }
            else{
                ans=guess;
                high=guess-1;
            }
        }
        return ans;
    }
}