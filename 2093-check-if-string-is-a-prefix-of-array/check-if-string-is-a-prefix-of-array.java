class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int a = 0, b = 0, c = -1,d = s.length();

        boolean bo = false;
        for (String i : words) {
            if (a + i.length() <= s.length()) {
                b++;
                if (s.substring(a, a + i.length()).equals(i)) {
                    if (c == -1) {
                        c = 0;
                    }
                    c++;
                } else {
                    break;
                }
            }
            System.out.println(b+" "+c);
            a += i.length();
            d -= i.length();
            if (a >= s.length()) {
                break;
            }
        }
        if (c == b && c != -1 && a>=s.length() && d>=0) {
            bo = true;
        }
        return bo;
    }
}