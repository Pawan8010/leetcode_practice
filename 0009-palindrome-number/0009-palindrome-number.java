class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int com=x;
        while(x>0){
            int ld=x%10;
            rev=(rev*10)+ld;
            x=x/10;
        }
        if(com==rev) return true;
        else return false;
        
    }
}