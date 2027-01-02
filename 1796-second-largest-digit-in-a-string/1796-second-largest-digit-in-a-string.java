class Solution {
    public int secondHighest(String s) {
        int h = -1;
        int sh= -1;
        for(int i= 0 ; i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            { int d = s.charAt(i)-'0';
                if(d!=h)
                {
                    if(d>h)
                    {
                         sh = h;
                    h = d;
                    }
                    else if( d!=sh && d>sh)
                    {
                        sh =d;
                    }
                }
                
              
            }
            
        }
        if(sh == h)
        {
            return -1;
        }
        return sh;
    }
}