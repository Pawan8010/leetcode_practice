class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        // int cnt=0;
        // int el=nums[0];
        // for(int i=0;i<nums.length;i++){
        //     if(cnt==0){
        //         cnt=1;
        //         el=nums[i];
        //     }
        //     else if(nums[i]==el){
        //         cnt++;
        //     }
        //     else{
        //         cnt--;
        //     }
        // } 
        // count=0
        // el=2


        // int cnt1=0;
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]==el){
        //         cnt1++;
        //     }
        // }
        // if(cnt1>nums.length/2) return el;
        // return -1;



        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }

        for(int key:map.keySet()){
            if(map.get(key)>(n/2)){
                return key;
            }
        }
        return -1;
        
    }
}