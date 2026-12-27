class Solution {
    public String trafficSignal(int timer) {
        String res="Invalid";
        if(timer==0){
            res="Green";
            return res;
        }
        else if(timer==30){
            res="Orange";
            return res;
        }
        else if(timer>30&&timer<=90){
            res="Red";
            return res;
        }
        return res;
    }
}