class Solution {
    public long findPermutationDifference(String s, String t) {
        Map<Integer , List<Integer>> mp1 = new HashMap<>();
        Map<Integer , List<Integer>> mp2 = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            if(!mp1.containsKey(s.charAt(i) - 'a'))
                mp1.put(s.charAt(i) - 'a' , new ArrayList<>());
            mp1.get(s.charAt(i) - 'a').add(i);
            
            if(!mp2.containsKey(t.charAt(i) - 'a'))
                mp2.put(t.charAt(i) - 'a' , new ArrayList<>());
            mp2.get(t.charAt(i) - 'a').add(i);
        }
        long result = 0;
        for(int i = 0 ; i < 26 ; i++){
            if(!mp1.containsKey(i))
                continue;
            List<Integer> l1 = mp1.get(i);
            List<Integer> l2 = mp2.get(i);
            for(int j = 0 ; j < l1.size() ; j++)
                result += Math.abs(l1.get(j) - l2.get(j));
        }
        return result;
    }
}