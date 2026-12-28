class Solution {

    static class SegmentTree{
        
        static int[] tree;
        static int[] nums;
        public SegmentTree(int[] nums){
            this.nums = nums;
            this.tree = new int[4 * nums.length];
        }

        public void build(int node , int low , int high){
            if(low == high){
                tree[node] = nums[low];
                return;
            }
            int mid = low + (high - low) / 2;
            build(2 * node + 1 , low , mid);
            build(2 * node + 2 , mid + 1 , high);
            tree[node] = gcd(tree[2 * node + 1] , tree[2 * node + 2]);
        }

        public int query(int node , int low , int high , int l , int r){
            if(r < low || high < l)
                return 0;
            if(l <= low && high <= r)
                return tree[node];
            int mid = low + (high - low) / 2;
            int left = query(2 * node + 1 , low , mid , l , r);
            int right = query(2 * node + 2 , mid + 1 , high , l , r);
            return gcd(left , right);
        }

        public int gcd(int a , int b){
            if(b == 0)
                return Math.abs(a);
            return gcd(b , a % b);
        }

    }
    public int subarrayGCD(int[] nums, int k) {
        SegmentTree tree = new SegmentTree(nums);
        int n = nums.length;
        tree.build(0 , 0 , n - 1);
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = i ; j < n ; j++){
                if(tree.query(0 , 0 , n - 1, i , j) == k)
                    count++;
            }
        }
        return count;
    }
}