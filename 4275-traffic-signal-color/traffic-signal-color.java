class Solution {
    public String trafficSignal(int timer) {
        String res="";
        if(timer==0){
            res="Green";
        }
        else if(timer==30){
            res="Orange";
        }else if(30<=timer && timer<=90){
            res="Red";
        }else{
            res="Invalid";
        } return res;
    }
}