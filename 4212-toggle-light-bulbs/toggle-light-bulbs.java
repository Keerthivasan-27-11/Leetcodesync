class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> on = new ArrayList<>();
        Set<Integer> res = new HashSet<>();
        for(Integer i:bulbs){
            res.add(i);
        }
        Set<Integer> re = new TreeSet<>(res);
        for(Integer i:re){
            int a= 0;
            for(Integer j:bulbs){
                if(i==j){
                    a++;
                }
            }
            if(a%2!=0){
                on.add(i);
            }
        }return on;
    }
}