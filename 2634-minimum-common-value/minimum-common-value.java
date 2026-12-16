class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int res = -22221;
        long a = 10000000000l;
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        for(int i:nums1){
            s1.add(i);
        }
        for(int i:nums2){
            s2.add(i);
        }
        for(int i:s1){
            if(s2.contains(i)){
                a = Math.min(a,i);
            }
        }
        if(a!=10000000000l){
            res = (int)a;
        }else{
            res = -1;
        }
       return res;
    }
}