class Solution {
    public int findNumbers(int[] nums) {
        int evenCount = 0;
        for(int n= 0;n <nums.length; n++){
            int count = 0;
            while( nums[n]>0 ){
                int digit =nums[n]%10;
                count++;
                nums[n]=nums[n]/10;
            }
            if(count %2==0){
                evenCount++;
            }
            // else{
            //     count=0;
            // }
        }
        return evenCount;
    }
}