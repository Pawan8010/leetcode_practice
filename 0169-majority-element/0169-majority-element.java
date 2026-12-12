class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int cnt=0;
        int el=nums[0];
        for(int i=0;i<nums.length;i++){
            if(cnt==0){
                cnt=1;
                el=nums[i];
            }
            else if(nums[i]==el){
                cnt++;
            }
            else{
                cnt--;
            }
        }

        int cnt1=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==el){
                cnt1++;
            }
        }
        return el;



        // HashMap<Integer,Integer>map=new HashMap<>();
        // for(int x:nums){
        //     map.put(x,map.getOrDefault(x,0)+1);
        // }

        // for(Map.Entry<Integer,Integer>e:map.entrySet()){
        //     if(e.getValue()>(n/2)){
        //         return e.getKey();
        //     }
        // }
        // return -1;
        
    }
}