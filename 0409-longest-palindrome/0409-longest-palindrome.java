class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> f=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            f.put(c,f.getOrDefault(c,0)+1);
        }
        boolean odd=false;
        int res=0;
        for(int val:f.values()){
            if(val%2==0){
                res+=val;
            }
            else{
                odd=true;
            }
        }
        if(!odd){
            return res;
        }
        for(int val:f.values()){
            if(val%2==1){
                res+=val-1;
            }
        }
        return res+1;
    }
}