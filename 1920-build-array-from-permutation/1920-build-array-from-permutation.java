class Solution {
    public int[] buildArray(int[] nums) {
        int numNums [] = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            numNums[i] = nums[nums[i]];
        }
        return numNums;
    }
}