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
		    int sum = 0 , min = Integer.MAX_VALUE;
		    for(int i = 0 ; i < n ; i++){
		        cost[i] = sc.nextInt();
		        if(cost[i] < min){
		            min = cost[i];
		        }
		        sum += min;
		    }
		    System.out.println(sum);
		}
	}
}
