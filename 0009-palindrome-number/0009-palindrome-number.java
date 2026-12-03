class Solution {
    public boolean isPalindrome(int x) {
       while(x<0){
        return false;
       } 
        int rev=0;
        int org=x;
       while(x>0){
       int dig=x%10;
       rev=rev*10+dig;
       x=x/10;
       }
       if(rev==org){
        return true;
       }
       return false;
    }
}