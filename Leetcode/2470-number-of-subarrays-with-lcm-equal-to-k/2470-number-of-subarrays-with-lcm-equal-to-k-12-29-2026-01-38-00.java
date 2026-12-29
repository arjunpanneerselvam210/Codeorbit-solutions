class Solution {

    public int gcd(int a , int b){
        if(b == 0)
            return a;
        return gcd(b , a % b);
    }

    public int lcm(int a , int b){
        return (a / gcd(a , b)) * b;
    }

    public int subarrayLCM(int[] nums, int k) {
        Map<Integer , Integer> prev = new HashMap<>();
        int ans = 0;
        for(int num : nums){
            Map<Integer , Integer> curr = new HashMap<>();
            if(k % num == 0){
                curr.put(num , 1);
                for(Map.Entry<Integer , Integer> entry : prev.entrySet()){
                    int l = lcm(entry.getKey() , num);
                    if(l <= k)
                        curr.put(l , curr.getOrDefault(l , 0) + entry.getValue());
                }
            }
            ans += curr.getOrDefault(k , 0);
            prev = curr;
        }
        return ans;
    }
}