class Solution {
    public int maxProfit(int[] prices) {
        int minprof=Integer.MAX_VALUE;
        int max=0;
        for(int i=0;i<prices.length;i++){

            minprof=Math.min(prices[i],minprof);

            int prof=prices[i]-minprof;

            max=Math.max(max,prof);
        }
        return max;
        
    }
}