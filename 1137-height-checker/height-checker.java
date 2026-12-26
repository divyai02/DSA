class Solution {
    public int heightChecker(int[] heights) {
        int [] expected = new int[heights.length];
        for(int i =0;i<heights.length;i++){
            expected[i] = heights[i];
        }
        for(int i =0;i<expected.length;i++){
        int min = Integer.MAX_VALUE;
        int minindex = -1;
        for(int j =i;j<expected.length;j++){
            if(expected[j]<min){
             min = expected[j];
             minindex = j;

            }

        }
        int temp = expected[minindex];
        expected[minindex] = expected[i];
        expected[i] = temp;
}
        
        int sum = 0;
        for(int i =0;i<heights.length;i++){
            if(expected[i]!=heights[i])
            sum+=1;

        }
        return sum;

        
    }
}