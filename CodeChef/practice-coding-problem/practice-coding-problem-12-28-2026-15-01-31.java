import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static class Pair{
        int first;
        int second;
        public Pair(int first){
            this.first = first;
            this.second = -1;
        }
        public Pair(int first , int second){
            this.first = first;
            this.second = second;
        }
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] nums = new int[n];
		for(int i = 0 ; i < n ; i++)
		    nums[i] = sc.nextInt();
		Map<Integer , Pair> mp = new HashMap<>();
		for(int i = 0 ; i < n ; i++){
		    if(!mp.containsKey(nums[i])){
		        mp.put(nums[i] , new Pair(i));
		    }
		    else{
		        mp.get(nums[i]).second = i;
		    }
		}
		long sum = 0;
		for(Map.Entry<Integer , Pair> entry : mp.entrySet()){
		    if(entry.getValue().second != -1)
		        sum += Math.abs(entry.getValue().first - entry.getValue().second);
		}
		System.out.println(sum);
	}
}
