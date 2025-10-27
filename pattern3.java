import java.util.Scanner;
class pattern3 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("enter the n:");
		int n=sc.nextInt();
		pattern3(n);
	}
	static void pattern3(int n){
	for(int row=0;row<n;row++){
		for(int col=0;col<n-row;col++){
			System.out.print("* ");
		}
				
System.out.println( );
	
	}
}
}

