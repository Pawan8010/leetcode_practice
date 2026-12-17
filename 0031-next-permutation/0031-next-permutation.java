class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int ind=-1;
        // finding breakup piint
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                ind=i;
                break;  
            }
        }

        if(ind>=0){
            for(int j=n-1;j>ind;j--){
                if(nums[j]>nums[ind]){
                    int temp=nums[ind];
                    nums[ind]=nums[j];
                    nums[j]=temp;
                    break;
                }
            }
        }
            rev(nums,ind+1,n-1);
        }

        public static void rev(int nums[],int start, int end){
            while(start<=end){
                int temp=nums[start];
                nums[start]=nums[end];
                nums[end]=temp;

                start++;
                end--;

            }
        
    }
}