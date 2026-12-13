class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long count = 0;
        for(int i = 0 ; i < n ; i++){
            int sum = 0 , num = nums[i];
            while(num > 0){
                sum += num % 10;
                num /= 10;
            }
            nums[i] = sum;
        }
        int[] freq = new int[82];
        for(int j = d ; j < n ; j++){
            freq[nums[j - d]]++;
            count += freq[nums[j]];
        }
        return count;
    }
}