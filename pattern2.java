
import java.util.Scanner;
class pattern2 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the n:");
		int n=sc.nextInt();
		pattern2(n);
	}
	static void pattern2(int n){
		for(int row=0;row<n;row++){
			for(int col=0;col<n;col++){
				System.out.print("* ");
			}
			System.out.println( );
	}
}
}

