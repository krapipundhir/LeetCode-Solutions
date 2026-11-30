class Solution {
    public String firstPalindrome(String[] words) {
        for(int i =0 ; i <words.length; i++){
            boolean palindrome = true ;
            int j = 0 ;
            int k = words[i].length()-1;
            while(j<k){
                if(words[i].charAt(j)!= words[i].charAt(k)){
                    palindrome = false;
                    break;
                }
                j++;
                k--;
            }
            if(palindrome){
                return words[i];
            }
        }
        return "";
    }
}