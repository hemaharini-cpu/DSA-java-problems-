import java.util.*;
class leftrotation
{
	public static void main(String []args){
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the n:");
		int n=sc.nextInt();
		int[]a={10,20,30,40,50};
		System.out.println(Arrays.toString(a));
		left(a,n);
		System.out.println(Arrays.toString(a));
}
public static void left(int[]a,int n){
	for(int k=0;k<n;k++){
		int first=a[0];
		for(int i=0;i<a.length-1;i++){
			a[i]=a[i+1];
		}
		a[a.length-1]=first;
	}
}
}
