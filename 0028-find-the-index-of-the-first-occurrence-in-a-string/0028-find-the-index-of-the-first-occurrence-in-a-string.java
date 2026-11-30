class Solution {
    public int strStr(String haystack, String needle) {
        int i=0;
        int j=0;
        int len=0;
        int res=-1;
        for(int k=0;k<=haystack.length()-needle.length();k++){
            i=k;
            j=0;
            len=0;
            while(j<needle.length() && haystack.charAt(i)==needle.charAt(j)){
                i++;
                j++;
                len++;
            }
            if(len==needle.length()){
                res=k;
                return res;
            }
        }
        return res;
    }
}