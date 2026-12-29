class Solution {
    public int gcd(int a , int b){
        if(b == 0)
            return a;
        return gcd(b , a % b);
    }
    public int subarrayGCD(int[] nums, int k) {
        Map<Integer , Integer> prev = new HashMap<>();
        int ans = 0;
        for(int num : nums){
            Map<Integer , Integer> curr = new HashMap<>();
            curr.put(num , curr.getOrDefault(num , 0) + 1);
            for(Map.Entry<Integer , Integer> entry : prev.entrySet()){
                int g = gcd(entry.getKey() , num);
                curr.put(g , curr.getOrDefault(g , 0) + entry.getValue());
            }
            ans += curr.getOrDefault(k , 0);
            prev = curr;
        }
        return ans;
    }
}