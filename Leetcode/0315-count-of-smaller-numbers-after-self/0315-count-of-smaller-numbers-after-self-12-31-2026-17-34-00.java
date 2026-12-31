class Solution {

    static class SegmentTree{

        static int[] arr;
        static int[] tree;

        public SegmentTree(int[] arr){
            this.arr = arr;
            this.tree = new int[4 * 20001];
        }

        public void update(int node , int low , int high , int idx){
            if(low == high){
                tree[node]++;
                return;
            }
            int mid = low + (high - low) / 2;
            if(idx <= mid)
                update(2 * node + 1 , low , mid , idx);
            else
                update(2 * node + 2 , mid + 1 , high , idx);
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
        
        public int query(int node , int low , int high , int l , int r){
            if(high < l || low > r)
                return 0;
            if(l <= low && high <= r)
                return tree[node];
            int mid = low + (high - low) / 2;
            int left = query(2 * node + 1 , low , mid , l , r);
            int right = query(2 * node + 2 , mid + 1 , high , l , r);
            return left + right;
        }
    }
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        SegmentTree tree = new SegmentTree(nums);
        for(int i = n - 1 ; i >= 0 ; i--){
            int idx = nums[i] + 10000;
            list.add(tree.query(0 , 0 , 20000 , 0 , idx - 1));
            tree.update(0 , 0 , 20000 , idx);
        }
        Collections.reverse(list);
        return list;
    }
}