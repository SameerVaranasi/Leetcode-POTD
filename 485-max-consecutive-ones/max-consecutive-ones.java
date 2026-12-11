class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int count = 0;

        for (int n : nums) {
            if (n == 0) {
                count = 0;// zero kabbati akaditho break aipothundi kabbati reset chesthuna cpounter
            } else {
                count++;//okaevala flow break avvatle so counter increse
            }
            //   2     4
            if (res < count) {
                res = count; // res =2
            }
            //res =3
        }

        return res;        
    }
}