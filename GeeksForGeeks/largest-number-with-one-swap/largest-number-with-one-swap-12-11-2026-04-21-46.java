class Solution {
    public String largestSwap(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = sb.length();
        for(int i = 0 ; i < n ; i++){
            int maxId = i;
            for(int j = i + 1 ; j < n ; j++){
                if(sb.charAt(j) >= sb.charAt(maxId))
                    maxId = j;
            }
            if(sb.charAt(maxId) > sb.charAt(i)){
                char ch = sb.charAt(maxId);
                sb.setCharAt(maxId , sb.charAt(i));
                sb.setCharAt(i , ch);
                break;
            }
        }
        return sb.toString();
    }
}