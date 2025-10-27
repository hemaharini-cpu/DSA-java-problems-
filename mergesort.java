import java.util.*;
class mergesort 
{
	public static void main(String[] args) 
	{
		int []a={12,4,5,267,74,983,24,9};
		System.out.println(Arrays.toString(a));
		divide(a,0,a.length-1);
		System.out.println(Arrays.toString(a));
	}
	public static void divide(int[]a,int l,int h){
		if(l==h)
			return ;
		int m=(l+h)/2;
		int left=0;
	int right=m+1;
		while(a[left]<m)
		divide(a,0,m);
		divide(a,m+1,h);
		merge(a,l,m,h);
		}
}
public static void merge(int[]a,int l,int m ,int h){
	
	int k[]=new int[a.length];
	int n=0;
	for(int i=l;i<a.length;i++){
		if(left< m && right >=h){
			k[n++]=a[left++];
			else
				k[n++]=a[right++];
			
			while(left<m){
				k[n++]=a[left++];
			}
			while(right> m+1){
				k[n++]=right[m ++];
			}
			while{
				a[i]=k[n++];
		}
		}
	}
}
}