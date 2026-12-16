class Solution {
    public void sortColors(int[] nums) {
    //   int low = 0, mid = 0, high = nums.length - 1;
    // while (mid <= high) {
    //     if (nums[mid] == 0) {
    //         int tmp = nums[low];
    //         nums[low++] = nums[mid];
    //         nums[mid++] = tmp;
    //     } else if (nums[mid] == 1) {
    //         mid++;tation typ$0
    //     } else {
    //         int tmp = nums[mid];
    //         nums[mid] = nums[high];
    //         nums[high--] = tmp;
        
    //     }
    int zc=0;
    int oc=0;
    int tc=0;
    for(int x :nums){
        if(x==0){
            zc++;
        }
        else if(x==1){
            oc++;
        }
        else{
            tc++;
        }
    }
    for(int i=0;i<nums.length;i++){
        if(zc>0){
            nums[i]=0;
            zc--;
        }
        else if(oc>0){
            
            nums[i]=1;
            oc--;
        }
        else {
            nums[i]=2;
            tc--;
        }
        }
    
    
    
    
    }
}