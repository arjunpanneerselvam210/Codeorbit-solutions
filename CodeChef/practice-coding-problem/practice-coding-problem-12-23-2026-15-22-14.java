import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0){
		    int n = sc.nextInt();
		    String s = sc.next();
		    boolean[] flag = new boolean[26];
		    int left = 0 , right = 0;
		    while(right < n){
		        while(right < n && s.charAt(right) == s.charAt(left))
		            right++;
		        if((right - left) % 2 == 1)
		            flag[s.charAt(left) - 'a'] = true;
		        left = right;
		    }
		    StringBuilder sb = new StringBuilder("");
		    for(int i = 0 ; i < 26 ; i++){
		        if(!flag[i])
		            sb.append((char)('a' + i));
		    }
		    System.out.println(sb.toString());
		}
	}
}
