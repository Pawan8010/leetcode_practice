class Solution {
    public boolean checkPerfectNumber(int num) {
        // taking iut all divisor
        //  if (num <= 1) return false;

        int div=0;
        for(int i=1;i<=Math.sqrt(num);i++){
            if(num%i==0){
                div+=i;
                if(i!=num/i){
                  div+=num/i;
            }
            }
          
        }

        return div-num==num;

        // sum of all divisor

        // compare
        
    }
}