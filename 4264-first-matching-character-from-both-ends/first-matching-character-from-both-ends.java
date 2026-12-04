class Solution {
    public int firstMatchingIndex(String s) {
        int a = -1;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)==s.charAt(s.length()-1-i)){
                a = i;
                break;
            }
        }return a;
    }
}