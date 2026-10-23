class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        int count=0;
        int mul=1;
        for(int i:nums)
        {
            if(i==0)
            {
                count++;
            }
            else
            {
                mul*=i;
            }
        }
        for(int i=0;i<n;i++)
        {
            if(nums[i]!=0)
            {
                if(count==0)
                {
                    ans[i]=mul/nums[i];
                }
                else
                {
                    ans[i]=0;
                }
            }
            else
            {
                if(count==1)
                {
                    ans[i]=mul;
                }
                else
                {
                    ans[i]=0;
                }
            }
        }
        return ans;
    }
   
}