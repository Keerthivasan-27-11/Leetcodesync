class Solution {
    public int thirdMax(int[] nums) {
        Set<Integer> li = new HashSet<>();
        int res = -(int)Math.pow(2,31);
        for(int i:nums){
            li.add(i);
            res=Math.max(i,res);
        }
        int[] a=new int[li.size()];
        int a1 = 0;
        if(a.length>=3){
        for(int i:li){
            a[a1++]=i;
        }
        Arrays.sort(a);
        int b = a.length;
        for(int i=0;i<Math.min(3,a.length);i++){
            b--;
        }
        res = a[b];
        }
        return res;
    }
}