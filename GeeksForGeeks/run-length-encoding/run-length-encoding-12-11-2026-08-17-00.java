class Solution {
    public static String encode(String s) {
        StringBuilder sb = new StringBuilder("");
        char cpy = s.charAt(0);
        int count = 0;
        for(int i = 0 ; i < s.length() ; i++){
            if(cpy == s.charAt(i))
                count++;
            else{
                sb.append(cpy);
                sb.append(count);
                count = 1;
                cpy = s.charAt(i);
            }
        }
        sb.append(cpy);
        sb.append(count);
        return sb.toString();
    }
}