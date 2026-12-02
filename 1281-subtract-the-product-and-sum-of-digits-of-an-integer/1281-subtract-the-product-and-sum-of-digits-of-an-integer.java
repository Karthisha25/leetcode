class Solution {
    public int subtractProductAndSum(int n) {
        int k=n;
        int sum=0;
        int prod=1;
        while(k>0){
            int dig=k%10;
            sum+=dig;
            prod*=dig;
            k=k/10;
        }
        int res= prod-sum;
        return res;
    }
}