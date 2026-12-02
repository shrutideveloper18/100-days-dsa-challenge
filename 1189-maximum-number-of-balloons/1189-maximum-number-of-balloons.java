class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character,Integer> need=new HashMap<>();
        HashMap<Character,Integer> have=new HashMap<>();
        String b="balloon";
        for(int i=0;i<b.length();i++){
            char c=b.charAt(i);
            need.put(c,need.getOrDefault(c,0)+1);
        }
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            have.put(c,have.getOrDefault(c,0)+1);
        }
        HashMap<Character,Integer> timesf=new HashMap<>();
        for(int i=0;i<b.length();i++){
            char c=b.charAt(i);
            int times;
            if(have.getOrDefault(c,0)!=0){
                times=have.getOrDefault(c, 0) / need.get(c);
            }
            else{
                 times=0;
            }
            timesf.put(c,times);
        }
        int minValue = Integer.MAX_VALUE;

        for (int value : timesf.values()) {
            if (value < minValue) {
                minValue = value;
            }
        }
        return minValue;
    }
}