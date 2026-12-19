class Solution {
    long mod = 1000000007;
    public int countGoodNumbers(long n) {
        long even = (n+1)/2;
        long odd = n/2;
        long a = power(even,5);
        long b = power(odd,4);
        return ((int)((a*b)%mod));


    }
    public long power(long exp,long base){
        long result =1;
        while(exp>0){
            if(exp%2==1){
                result =( result*base )%mod;
            }
            base = (base*base)%mod;
            exp = exp/2;

        }
        return result;
    }
}