class Solution {
    public long subArrayRanges(int[] nums) {
      long sum = 0;
      for(int i = 0; i< nums.length;i++)
      {
        long minm = nums[i];
        long maxm = nums[i];
        for(int j = i+1;j<nums.length;j++)
        {
            minm = Math.min(nums[j],minm);
            maxm= Math.max(nums[j],maxm);
            sum += maxm-minm;
        }
      }  
      return sum;
    }
}