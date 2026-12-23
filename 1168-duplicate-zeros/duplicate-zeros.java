class Solution {
    public void duplicateZeros(int[] arr) {
        int n=arr.length;
        int a[]=new int[n];
        int k=0;
        for(int i=0;i<n;i++)
        {
            if(k==n) break;
            a[k]=arr[i];
            if(arr[i]==0)
            {
                k++;
                if(k==n) break;
                a[k]=0;
            }
            k++;
        }
        for(int i=0;i<n;i++)
        arr[i]=a[i];
    }
}