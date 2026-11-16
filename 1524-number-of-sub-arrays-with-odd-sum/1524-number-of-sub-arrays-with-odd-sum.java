class Solution {
    public int numOfSubarrays(int[] arr) {
        long count = 0;
        
        
        int even = 0;
        int odd = 0;
        int s =0;
        for(int i = 0; i<arr.length;i++)
        {
           
            s+=arr[i];
            if(s%2 == 1)
            {
                odd++;
                count+=1+even;
            }
            else
            {
                even++;
                count+=odd;
            }

        }
        
        return (int)(count%1000000007);
    }
}