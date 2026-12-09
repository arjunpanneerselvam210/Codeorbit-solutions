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
		    int[] cost = new int[n];
		    int min = Integer.MAX_VALUE;
		    for(int i = 0 ; i < n ; i++){
		        cost[i] = sc.nextInt();
		        min = Math.min(min , cost[i]);
		    }
		    int sum = 0;
		    for(int i = 0 ; i < n ; i++){
		        if(2 * min < cost[i])
		            sum += (2 * min);
		        else
		            sum += cost[i];
		    }
		    System.out.println(sum);
		}
	}
}
