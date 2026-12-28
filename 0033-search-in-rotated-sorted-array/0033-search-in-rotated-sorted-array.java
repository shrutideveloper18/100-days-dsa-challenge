class Solution {
    public int search(int[] nums, int target) {
        int low=0;
        int high=nums.length-1;
        int n=nums.length-1;
        while(low<=high){
            int guess=(low+high)/2;
            if(nums[guess]==target){
                return guess;
            }
            //part 1
            if(nums[guess]>nums[n]){
                if(nums[guess]<target){
                    //go right
                    low=guess+1;
                }
                else{
                    if(target<nums[0]){
                        //go right
                        low=guess+1;
                    }
                    else{
                        //go left
                        high=guess-1;
                    }
                }
            }
            if(nums[guess]<=nums[n]){
                if(nums[guess]>target){
                    high=guess-1;
                }
                else{
                    if(nums[n]<target){
                        high=guess-1;
                    }
                    else{
                        low=guess+1;
                    }
                }
            }
        }
        return -1;
    }
}