class Solution {
    public int minDeletion(String s, int k) {
        Set<Character> str = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            str.add(s.charAt(i));
        }
        int res = 0;
        if (str.size() > k) {
            int[] count = new int[str.size()];int b = 0;
            for (Character i : str) {
                int a = 0;
                for (int j = 0; j < s.length(); j++) {
                    if (s.charAt(j) == i) {
                        a++;
                    }
                }
                count[b++]=a;
                System.out.print(a);
            }
            System.out.println(str);
            int a = 16,in = 0,n = str.size();
            while(true){
                if(n<=k){
                    break;
                }
                a=16;
                for(int i = 0;i<count.length;i++){
                    if(count[i]!=0 && a>=count[i]){
                        a=count[i];
                        in = i;
                    }
                }
                count[in]=a-a;
                res+=a;
                n--;
            }
        }return res;
    }
}