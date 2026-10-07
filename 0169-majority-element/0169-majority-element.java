class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        int max=0;
        int res=0;
        for(int i:hm.keySet())
        {
            if(max<hm.get(i))
            {
                max=hm.get(i);
                res=i;
            }
        }
        return res;
    }
}