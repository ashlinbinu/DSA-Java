class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int x= 0;
        String s2 ="";
        for(int i = 0; i<Math.min(s.length(),words.length);i++)
        {
            if(x+words[i].length()<=s.length())
            {
                s2+=words[i];
                x+=words[i].length();
                            }
        }
        return s.equals(s2);
        
    }
}