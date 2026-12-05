class Solution {
    public boolean containsDuplicate(int[] nums) {
        int cnt=0;
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
            }
            else{
                 cnt++;
            }
           
        }
        if(cnt>=1){
            return true;
        }
        else{
            return false;
        }
    }
}