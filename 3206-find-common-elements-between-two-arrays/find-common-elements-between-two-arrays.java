class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int ans1 = 0;
        int ans2 = 0;
        int i =0;
        int j =0;
        int countone = 0;
        int counttwo = 0;
        while(i<nums1.length && j <nums2.length){
            if(nums1[i]<nums2[j]){
                i++;
            }
            else if(nums1[i]>nums2[j]){
                j++;
            }
            else{
                int value = nums1[i];
                while(i<nums1.length && nums1[i]==value){
                    countone++;
                    i++;
                }
                while(j<nums2.length && nums2[j]==value){
                      counttwo++;
                    
                        j++;

                }
            }
            
        
    }
    ans1 = countone;
            ans2 = counttwo;
            int [] arr = new int[2];
            arr[0] = ans1;
            arr[1] = ans2;
            return arr;
}
}