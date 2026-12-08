class Solution {
    public int removeDuplicates(int[] nums) {

        int i=0;
        for(int j=0;j<nums.length;j++){
            if(nums[i]!=nums[j]){
                i++;
                nums[i]=nums[j];
            }
        }
        return i+1;
    //   LinkedHashSet<Integer> set = new LinkedHashSet<>();

    //     for(int x:nums){
    //         set.add(x);
    //     }
    //     int size=set.size();
    //     int i=0;
    //     for(int n:set){
    //         nums[i]=n;
    //         i++; 
    //     }
    //      return size;
    }
}