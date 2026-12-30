class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> f=new HashMap<>();
        for(String s:arr){
            String p=s;
            f.put(p,f.getOrDefault(p,0)+1);
        }
        int count=0;
        for(String s:arr){
            if(f.get(s)==1){
                count++;
                if(count==k){
                    return s;
                }
            }
        }
        return "";
    }
}