class Solution {
    public int removeDuplicates(int[] nums) {
      LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for(int x:nums){
            set.add(x);
        }
        int size=set.size();
        int i=0;
        for(int n:set){
            nums[i]=n;
            i++; 
        }
         return size;
    }
}