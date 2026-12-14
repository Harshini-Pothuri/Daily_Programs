class Solution {
    public int[] findDiagonalOrder(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length,key;
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        int result[]=new int[m*n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                key=i+j;
                if(!map.containsKey(key))
                    map.put(key,new ArrayList<>());
                map.get(key).add(matrix[i][j]);
            }
        }
        int k=0;
        for(int i=0;i<m+n-1;i++)
        {
            List<Integer> list=map.get(i);
            if(i%2==0)
            {
                for(int j=list.size()-1;j>=0;j--)
                {
                    result[k++]=list.get(j);
                }
            }
            else{
                for(int j=0;j<list.size();j++)
                {
                    result[k++]=list.get(j);
                }
            }
        }
        return result;
    }
}