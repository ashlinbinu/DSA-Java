class Solution {
    public long maxProduct(int[] nums) {
        long maxm = Integer.MIN_VALUE;
        long maxm2 = Integer.MIN_VALUE;
        long minm = Integer.MAX_VALUE;
        long minm2 = Integer.MAX_VALUE;
        for(int i = 0;i< nums.length;i++)
        {
            if(nums[i]>=maxm)
            {
                maxm2 =maxm;
                maxm = Math.max(nums[i],maxm);
                
            }else if (nums[i] > maxm2) {
                maxm2 = nums[i];
            }
            if(nums[i]<=minm)
            {
                minm2 =minm;
                minm = Math.min(nums[i],minm);
                
            }else if (nums[i] < minm2) {
                minm2 = nums[i];
            }
        }

      long opt1 = maxm * maxm2 * 100000L;
        long opt2 = minm * minm2 * 100000L;
        long opt3 = maxm * minm * -100000L;
return Math.max(opt1, Math.max(opt2, opt3));
    }
}