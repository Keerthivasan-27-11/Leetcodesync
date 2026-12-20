class Solution {
    public int rotatedDigits(int n) {
        int count = 0;
        for(int i = 1;i<=n;i++){
            int c = i;
            boolean b = false;
            while(c>0){
                int a = c%10;
                if(a==3||a==4||a==7){
                    b = false;
                    break;
                }else if(a==2||a==5||a==6||a==9){
                    b = true;
                }
                c/=10;
            }
            if(b==true){
                count++;
            }
        }return count;
    }
}