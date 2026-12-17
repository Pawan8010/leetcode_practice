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
    // StringBuilder sb=new StringBuilder(s);
    // String rev=sb.reverse().toString();
   
    String res="";
    // int left=0;
    // int right=s.length()-1;
    // while(left<right){
    //     if(s.charAt(left)!=s.charAt(right)){
    //         left++;
    //         right--;
    //     }
    //     res+=s.charAt()
    // }
    // if(s.length()==2){
    //     res+=s.charAt(0);
    // }
    // else{

    
    for(int i=0;i<s.length();i++){
      for(int j=i;j<s.length();j++){
        if(func(s,i,j)==true){
            if(j-i+1>res.length()){
                res=s.substring(i,j+1);
            }
        }
      }
        
     }
    // }
    return res;
    }
}