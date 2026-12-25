class Solution {
    public int sumFourDivisors(int[] nums) {
        int res = 0;
        for(int i:nums){
            int a = 0,b = 0;
            for(int j = 1;j<=i;j++){
                if(i%j==0){
                    a+=j;
                    b++;
                }
                if(b>4){
                    break;
                }
            }if(b==4){
            res+=a;}
        }   return res;
    }
}