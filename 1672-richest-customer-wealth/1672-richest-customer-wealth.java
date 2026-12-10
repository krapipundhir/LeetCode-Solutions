class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        for(int i=0; i<accounts.length; i++){
            int currentWealth= 0;
            for(int k=0; k<accounts[i].length; k++ ){
                currentWealth += accounts[i][k];
            }
            if(currentWealth > maxWealth){
                maxWealth = currentWealth;
            }
        }
        return maxWealth;
    }
}