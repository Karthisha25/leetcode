class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int left=0;
        int maxi=0;
        for(int i=0; i<nums.length;i++){
            if(nums[i]==0){
                left=i+1;
            }
            maxi=Math.max(maxi, i-left+1);
        }
        return maxi;
    }
}