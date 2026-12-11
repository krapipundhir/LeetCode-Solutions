class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        ArrayList <Integer> resul = new ArrayList <> (); 
        for(int i =0; i<words.length;i++){
            for(int j = 0; j < words[i].length(); j++ ){
                if( words[i].charAt(j) == x ){
                    resul.add(i);
                    break;
                }
            }
        }
        return resul;
    }
}