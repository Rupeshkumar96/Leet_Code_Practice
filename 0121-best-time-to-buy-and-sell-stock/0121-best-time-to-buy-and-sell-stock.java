class Solution {
    public int maxProfit(int[] a) {
        int bestbuy=a[0];
        int maxprice=0;
        for(int i=0;i<a.length;i++)
        {
            if(a[i]>bestbuy)
            {
                maxprice=Math.max(maxprice,a[i]-bestbuy);
            }
            bestbuy=Math.min(bestbuy,a[i]);
        }
        return maxprice;
    }
}