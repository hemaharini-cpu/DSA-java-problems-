import java.util.*;
class rightrotation
{
	public static void main(String[]args){
		Scanner sc=new Scanner (System.in);
		int[]a={10,20,30,40,50};
		System.out.println(Arrays.toString(a));
		System.out.println("entr the n:");
		int n=sc.nextInt();
		right(a,n);
		System.out.println(Arrays.toString(a));
}
public static void right(int[]a,int n){
	for(int k=0;k<n;k++){
		int last=a[a.length-1];
		for(int i=a.length-1;i>0;i--){
			a[i]=a[i-1];
		}
		a[0]=last;
	}
}
}