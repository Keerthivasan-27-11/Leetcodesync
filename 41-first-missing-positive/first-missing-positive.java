class Solution {
    public int firstMissingPositive(int[] nums) {
        int miss = 0;
        Set<Integer> s = new HashSet<>();
        for(int i:nums){
            s.add(i);
        }
        for(int i = 1;i<(int)Math.pow(2,31);i++){
            if(s.contains(i)){

            }else{
                miss=i;
                break;
            }
        }
        return miss;
    }
}