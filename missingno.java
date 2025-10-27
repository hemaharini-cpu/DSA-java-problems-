import java.util.*;
class missingno 
{
	public static void main(String[] args) 
	{
		int[]a={1,4,7,10,13};
		
		System.out.println(Arrays.toString(a));
		missingno(a);
	}
	public static void missingno(int[]a){
		int n=20;
		
		for(int k=1;k<=n;k++){
			boolean flag=false;
			for(int i=0;i<a.length;i++){
			if(k==a[i]){
				flag=true;
				break;
			}
			}
			if (!flag){
				System.out.println(k);
			}
		}
	}

}
