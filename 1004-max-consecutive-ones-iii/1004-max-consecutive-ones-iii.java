class Solution {
    public int longestOnes(int[] nums, int k) {
        int zc=0;
        int left=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                zc++;
            }
            if(zc>k){
                if(nums[left]==0){
                    zc--;  
                }
                left++;
            }
        }
        return nums.length-left;
        
    }
}