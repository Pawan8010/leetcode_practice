class Solution {
    private boolean func(String s,int i,int j){
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
       return true;
      
    }
    public String longestPalindrome(String s) {
 if (s == null || s.length() == 0) return "";  
 String res = s.substring(0, 1);
   

        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if(func(s,i,j)==true){
                    if(j-i+1>res.length()){
                        res=s.substring(i,j+1);
                    }
                }
            }
        }
        return res;
   
    }
}