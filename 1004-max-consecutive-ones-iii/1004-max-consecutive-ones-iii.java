class Solution {
    public int longestOnes(int[] nums, int k) {
        int count=0;
        int zc=0;
        int left=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                zc++;
            }
            while(zc>k){
                if(nums[left]==0){
                    zc--;  
                }
                left++;
            }
            count=Math.max(count,i-left+1);

        }
        return count;
        
        
    }
}