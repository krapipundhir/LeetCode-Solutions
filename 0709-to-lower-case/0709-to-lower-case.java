class Solution {
    public String toLowerCase(String s) {
        StringBuilder reConstruct = new StringBuilder();
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch >='A'&& ch<='Z'){
               ch = (char)(ch+32);
                reConstruct.append(ch);
            }else{
                reConstruct.append(s.charAt(i));
            }
        }
        return reConstruct.toString();
    }
}