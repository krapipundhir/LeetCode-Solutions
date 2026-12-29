class Solution {
    public int minOperations(int[] nums) {
        if(nums.length<2){
            return 0 ;
        }
        int operations = 0 ; 
        for(int i=0; i<nums.length-1; i++){
            if(nums[i+1]<=nums[i]){
                int target = nums[i]+1;
                operations+= target-nums[i+1] ;
                nums[i+1] =target;
            }
        }
        return operations;
    }
}