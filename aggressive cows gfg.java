class Solution {
    public boolean fun(int[] arr, int n,int k,int guess){
        int cows=1;
        int pos=arr[0];
        for(int i=1;i<n;i++){
            int dis=arr[i]-pos;
            if(dis<guess){
                continue;
            }
            else{
                cows++;
                pos=arr[i];
            }
        }
        if(cows>=k){
            return true;
        }
        else{
            return false;
        }
    }
    public int aggressiveCows(int[] arr, int k) {
        // code here
        int n=arr.length;
        Arrays.sort(arr);
        int low=1;
        int high=arr[n-1]-arr[0];
        int res=-1;
        while(low<=high){
            int guess=(low+high)/2;
            boolean ans=fun(arr,n,k,guess);
            if(ans){
                res=guess;
                low=guess+1;
            }
            else{
                high=guess-1;
            }
        }
        return res;
    }
}
