class Solution {
    public int averageValue(int[] nums) {
        int result  = 0,count = 0;
        for(int i:nums){
            if(i%2==0 && i%3==0){
                result+=i;
                count++;
            }
        }
        if(count!=0){
            result=result/count;
        }else{
            result=0;
        }
        return result;
    }
}