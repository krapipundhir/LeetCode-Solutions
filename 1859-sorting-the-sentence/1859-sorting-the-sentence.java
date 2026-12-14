class Solution {
    public String sortSentence(String s) {
        String[] words =s.split(" ");
        String[] res = new String[ words.length ];
        for(int i=0; i< words.length; i++){
            // String word = words[i]; 
            int len =words[i].length();
            int pos = words[i].charAt(len-1)-'1';
            res[pos]= words[i].substring(0,len-1);
        }
        return String.join(" ", res); 
    }
}