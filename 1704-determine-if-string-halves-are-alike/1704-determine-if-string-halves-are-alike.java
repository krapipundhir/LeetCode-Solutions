class Solution {
    public boolean halvesAreAlike(String s) {
        int i = 0 ;
        int j= s.length()- 1;
        int count1 = 0;
        int count2 = 0;
        while(i<j){
            char ch = s.charAt(i);
            char ch2 =s.charAt(j);
            if(ch == 'a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                count1++;
            }
            if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                count1++;
            }
            if(ch2 == 'a'|| ch2 =='e'||ch2=='i'||ch2 =='o'||ch2=='u'){
                count2 ++; 
            }
            if(ch2=='A'||ch2=='E'||ch2 =='I'||ch2=='O'||ch2 =='U'){
                count2 ++;
            }
            i++;
            j--;
        }
        return count1 == count2;
        
    }
}