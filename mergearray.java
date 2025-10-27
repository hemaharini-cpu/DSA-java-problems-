import java.util.*;
class mergearray
{
	public static void main(String[] args) 
	{
		int[]a={10,20,30,40};
		int[]b={50,60,70,80};
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		int[]res=merge(a,b);
		System.out.println(Arrays.toString(res));
	}
	public static int[] merge(int[]a,int[]b){
		int[]res=new int[a.length+b.length];
		for(int i=0,m=0,n=0;i<res.length;i++){
			if(m< a.length)
				res[i]=a[m++];
				else if(n<b.length)
					res[i]=b[n++];
}
return res;
	}
}
