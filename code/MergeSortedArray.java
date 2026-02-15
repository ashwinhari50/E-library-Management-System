package code;
import java.util.*;
public class MergeSortedArray {
    public static int[] fun(int a[],int b[],int n,int m)
    {
    	int c[]=new int[m+n];
    	int in=0;
    	for(int i=0;i<n;i++)
    	{
    		
    		c[in]=b[i];
    		in++;
    	}
    	for(int i=0;i<m;i++)
    	{
    		
    		c[in]=a[i];
    		in++;
    	}
    	Arrays.sort(c);
    	return c;
    }
	public static void main(String[] args) {
		Scanner o=new Scanner(System.in);
		System.out.println("Enter the array size1 :");
		int n=o.nextInt();
		System.out.println("Enter the array values :");
		int b[]=new int[n];
		for(int i=0;i<n;i++)
		{
			b[i]=o.nextInt();
		}
		System.out.println("Enter the array size2 :");
		int m=o.nextInt();
		int a[]=new int[m];
		System.out.println("Enter the array values :");
		for(int j=0;j<m;j++)
		{
			a[j]=o.nextInt();
		}
		int res[]=fun(a,b,n,m);
		System.out.println("The result is:");
		for(int i:res)
		{
			System.out.println(i);
		}
	}

}
