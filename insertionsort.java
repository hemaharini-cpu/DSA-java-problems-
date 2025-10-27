import java.util.*;
class insertionsort
{
	public static void main(String[] args) 
	{
		int[]a={4,6,2,3,8,0,1};
		for(int i=1;i<a.length;i++){
			int cur=a[i];
			int pre=i-1;
			while(pre >=0 && a[pre]> cur){
				a[pre+1]=a[pre];
				pre--;
			}
			a[pre+1]=cur;
		}
		System.out.println(Arrays.toString(a));
	}
}
