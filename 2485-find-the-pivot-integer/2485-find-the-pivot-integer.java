class Solution {
    public int pivotInteger(int n) {
        int left = 1 , right =n;
        int leftSum = left , rightSum=right;
        while(left<right){
            if(leftSum> rightSum){
                right-- ;
                rightSum+=right;
            }
            else{
                left++ ;
                leftSum+=left ;
            }
        }
        if(rightSum==leftSum){
            return left;
        }
        else{
            return -1;
        }
    }
}