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
		    StringBuilder sb = new StringBuilder(sc.next());
		    int idx = n - 1;
		    for(int i = 0 ; i < n - 1 ; i++){
		        if(sb.charAt(i) > sb.charAt(i + 1)){
		            idx = i;
		            break;
		        }
		    }
		    sb.deleteCharAt(idx);
		    System.out.println(sb);
		}
	}
}
