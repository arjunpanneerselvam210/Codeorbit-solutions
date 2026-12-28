class Solution {

    public int gcd(int a , int b){
        if(b == 0)
            return a;
        return gcd(b , a % b);
    }

    public int subarrayGCD(int[] nums, int k) {
        int count = 0 , n = nums.length;
        for(int i = 0 ; i < n ; i++){
            int g = nums[i];
            for(int j = i ; j < n ; j++){
                g = gcd(g , nums[j]);
                if(g == k)
                    count++;
                if(g < k)
                    break;
            }
        }
        return count;
    }
}