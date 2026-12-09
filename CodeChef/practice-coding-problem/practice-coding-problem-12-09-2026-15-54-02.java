import java.util.*;
import java.lang.*;
import java.io.*;
class Pair{
    int first;
    int second;
    public Pair(int first , int second){
        this.first = first;
        this.second = second;
    }
}
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-- > 0){
		    int n = sc.nextInt();
		    List<Pair> list = new ArrayList<>();
		    for(int i = 1 ; i <= n ; i++){
		        list.add(new Pair(i , sc.nextInt()));
		    }
		    Collections.sort(list , (a , b) -> {
		        return Integer.compare(a.second , b.second);
		    });
		    for(int i = 0 ; i < n ; i++){
		        System.out.print(list.get(i).first + " ");
		    }
		    System.out.println();
		}
	}
}
