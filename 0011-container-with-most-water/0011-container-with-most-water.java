class Solution {
    public int maxArea(int[] height) {
        int maxarea=Integer.MIN_VALUE;
        int left=0;
        int right=height.length-1;
        while(left<right)
        {
            int width=right-left;
            int heights=Math.min(height[left],height[right]);
            int currarea=width*heights;
            if(currarea>maxarea)
            {
                maxarea=currarea;
            }
            if(height[left]<height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }
        return maxarea;
    }
}