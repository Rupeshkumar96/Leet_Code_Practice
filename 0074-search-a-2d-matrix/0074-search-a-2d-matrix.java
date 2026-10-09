class Solution {
    public boolean searchindex(int[][] mat, int target,int row)
    {
        int rowend=mat[0].length;
        int st=0,end=rowend-1;
        int mid=st+(end-st)/2;
        while(st<=end)
        {
            if(mat[row][mid]==target)
            {
                return true;
            }
            else if(mat[row][mid]<target)
            {
                st=mid+1;
            }
            else
            {
                end=mid-1;
            }
            mid=st+(end-st)/2;
        }
        return false;
    }
    public boolean searchMatrix(int[][] mat, int target) {
       int st=0;
       int end=mat.length-1;
       int n=mat[0].length;
       int mid=st+(end-st)/2;
       while(st<=end)
       {
            if(mat[mid][0]<=target && mat[mid][n-1]>=target)
            {
                return searchindex(mat,target,mid);
            }
            else if(mat[mid][n-1]<target)
            {
                st=mid+1;
            }
            else
            {
                end=mid-1;
            }
            mid=st+(end-st)/2;
        }
       return false;
    }
}