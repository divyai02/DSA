class Solution {
    public int minimumDeletions(int[] nums) {
        int max = Integer.MIN_VALUE;
        int MaxIndex = -1;
        for(int i =0;i<nums.length;i++){
            if(nums[i]>max){
                max = nums[i];
                MaxIndex = i;
            }
        }
         int MinIndex = -1;
          int min = Integer.MAX_VALUE;
          for(int i =0;i<nums.length;i++){
            if(nums[i]<min){
                min = nums[i];
                MinIndex = i;
            }
          }
        int front=  Math.max(MaxIndex,MinIndex)+1;
        int back = nums.length - Math.min(MaxIndex,MinIndex);
        int frontback = (Math.min(MaxIndex,MinIndex)+1) + (nums.length - Math.max(MaxIndex,MinIndex));

        if(front<=back && front<=frontback){
            return front;

        }
        else if(back<=front && back<=frontback){
            return back;
        }
        else{
            return frontback;
        }
        


        
        
          
}
}