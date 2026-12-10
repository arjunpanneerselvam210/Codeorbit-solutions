class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String , List<String>> mp = new HashMap<>();
        for(String s : strs){
            char[] temp = s.toCharArray();
            Arrays.sort(temp);
            String sorted = new String(temp);
            if(!mp.containsKey(sorted))
                mp.put(sorted , new ArrayList<>());
            mp.get(sorted).add(s);
        }
        List<List<String>> list = new ArrayList<>();
        for(Map.Entry<String , List<String>> entry : mp.entrySet()){
            list.add(entry.getValue());
        }
        return list;
    }
}