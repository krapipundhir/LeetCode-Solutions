class Solution {
    public char findTheDifference(String s, String t) {
        char v []= s.toCharArray();
        char z[] = t.toCharArray();
        Arrays.sort(v);
        Arrays.sort(z);
        for(int i =0; i<v.length;i++){
            if(v[i]!=z[i]){
                return z[i];
            }
        }
        return z[z.length-1];
    }
}