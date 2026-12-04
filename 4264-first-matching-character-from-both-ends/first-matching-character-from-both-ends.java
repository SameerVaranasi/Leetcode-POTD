class Solution {
    public int firstMatchingIndex(String s) {
        int last = s.length();
        for(int i = 0; i<=s.length()/2;i++){
            if(s.charAt(i)==s.charAt(last-i-1)){
                return i;
            }
        }
        return -1;
    }
}