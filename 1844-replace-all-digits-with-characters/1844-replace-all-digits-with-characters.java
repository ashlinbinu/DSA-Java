class Solution {
    public String replaceDigits(String s) {
        StringBuilder s2 = new StringBuilder();
        s2.append(s.charAt(0));
        for(int i = 1;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                s2.append((char)((int)s.charAt(i-1)+(s.charAt(i)-'0')));
            }
            else
            {
                s2.append(s.charAt(i));
            }
        }
        return s2.toString();
    }
}