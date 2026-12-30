class Solution {
    public int largestAltitude(int[] gain) {
        int maxCurrentAltitude =0;
        int maxAltitude =0; 
        for(int i=0;i<gain.length;i++){
            maxCurrentAltitude+=gain[i];
            if(maxAltitude<maxCurrentAltitude){
                maxAltitude=maxCurrentAltitude;
            }
        }
        return maxAltitude;
    }
}