class Solution {
    public List<List<Integer>> fourSum(int[] a, int target) {
        Arrays.sort(a);
        List<List<Integer>> result=new ArrayList<>();
        int n=a.length;
        for(int i=0;i<n-3;i++)
        {
            if(i>0 && a[i]==a[i-1]) continue;

            for(int j=i+1 ; j<n-2 ; j++)
            {
                if(j>i+1 && a[j]==a[j-1]) continue;

                long remaintarget=(long)target-a[i]-a[j];

                int left=j+1;
                int right=n-1;
                while(left<right)
                {
                    if(a[left]+a[right]<remaintarget) left++;
                    else if(a[left]+a[right]>remaintarget) right--;
                    else
                    {
                        result.add(Arrays.asList(a[i],a[j],a[left],a[right]));

                        //skip duplcate
                        int prevleft=a[left],prevright=a[right];
                        while(left < right && a[left]==prevleft) left++;
                        while(left < right && a[right]==prevright) right--;
                    }
                }
            }
        }
        return result;
    }
}