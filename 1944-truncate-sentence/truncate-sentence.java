class Solution {
    public String truncateSentence(String s, int k) {
        String[] result = s.trim().split("\\s+");
        String str ="";
        for(int i = 0 ; i < k ; i++){
            str+=result[i];
            if(i < k-1){
                str+=" ";
            }
        }
        return str;
    }
}