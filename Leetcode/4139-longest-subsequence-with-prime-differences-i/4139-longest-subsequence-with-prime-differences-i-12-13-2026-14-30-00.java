class Solution {

    public boolean isPrime(int n){
        if(n <= 1)
            return false;
        if(n == 2)
            return true;
        for(int i = 2 ; i * i <= n ; i++){
            if(n % i == 0)
                return false;
        }
        return true;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length , count = 1 , prev = 0;
        for(int i = 0 ; i < n ; i++){
            if(isPrime(i - prev)){
                count++;
                prev = i;
            }
        }
        return count;
    }
}