class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == divisor){
            return 1;
        }
        boolean sign = true;
        if((dividend>=0 && divisor<0) || (divisor>0 && dividend<0)){
            sign=false;
        }
        long n = Math.abs((long)dividend);
        long d = Math.abs((long)divisor);
        long ans = 0;
        while(n>=d){
            int counter = 0;
            while(n>=(d<<(counter+1))){
                counter++;
            }
            ans+=(1L<<counter);
            n = n - (d<<counter); 
        }
        if(ans>Integer.MAX_VALUE && sign == true){
            return Integer.MAX_VALUE;
        }
        if(ans>2147483648L && sign==false){
            return Integer.MIN_VALUE;
        }
        return sign ? (int)ans : (~(int)ans+1);
    }
}