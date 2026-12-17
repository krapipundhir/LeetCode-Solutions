class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        String arr[] =  text.split(" ");
        int count = 0;
        for(int i  = 0; i< arr.length ; i++){
            boolean canType = true ;
            for(int j=0;j <arr[i].length(); j++){
                for(int k = 0;k< brokenLetters.length(); k++ ){
                    if(arr[i].charAt(j) ==brokenLetters.charAt(k)){
                        canType =false;
                        break;
                    }
                }
                if( !canType){
                    break;
                }
            }
            if(canType){
                count++;
            }
        }
        return count;
    }
}