import java.util.*;
class Solution {
    public boolean fun(int[] arr,int stud,long limit,int  n){
        int k=1;
        long page=0;
        for(int i=0;i<n;i++){
            if(page+arr[i]<=limit){
                page+=arr[i];
            }
            else{
                k++;
                page=arr[i];
                if(k>stud){
                    return false;
                }
            }
        }
        return true;
    }
    public int findPages(int[] arr, int k) {
        // code here
        int n=arr.length;
        if(n<k){
            return -1;
        }
        long res=-1;
        long low=0;
        long high=0;
        for(int i=0;i<n;i++){
            low=Math.max(low,arr[i]);
            high+=arr[i];
        }
        while(low<=high){
            long guess=(low+high)/2;
            boolean ans=fun(arr,k,guess,n);
            if(ans){
                res=guess;
                high=guess-1;
            }
            else{
                low=guess+1;
            }
        }
        return (int) res;
    }
}
