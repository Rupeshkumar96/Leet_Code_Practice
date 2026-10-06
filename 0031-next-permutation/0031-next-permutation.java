class Solution {
    public void nextPermutation(int[] a) {
        int pivot=-1;
        int n=a.length;
        for(int i=n-2;i>=0;i--)
        {
            if(a[i]<a[i+1]) 
            {
                pivot=i;
                break;
            }
        }
        if(pivot==-1)
        {
            Arrays.sort(a);
            return;
        }
        for(int i=n-1;i>pivot;i--)
        {
            if(a[pivot]<a[i])
            {
                int temp = a[i];
                a[i] = a[pivot];
                a[pivot] = temp;
                break;
            }
        }
        Arrays.sort(a,pivot+1,n);
    }
}