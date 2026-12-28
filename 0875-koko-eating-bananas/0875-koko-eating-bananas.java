class Solution {
    public long guessfn(int[] arr,int n,int speed){
        long h=0;
        for(int i=0;i<n;i++){
            h=h+arr[i]/speed;
            if(arr[i]%speed!=0){
                h++;
            }
        }
        return h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int low=1;
        int max = piles[0];
        int res=-1;
        for (int i = 1; i < piles.length; i++) {
            if (piles[i] > max) {
            max = piles[i];
        }
        }
        int high=max;
        while(low<=high){
            int guess=(low+high)/2;
            long hour=guessfn(piles,n,guess);
            if(hour>h){
                low=guess+1;
            }
            else{
                res=guess;
                high=guess-1;
            }

        }
        return res;
    }
}