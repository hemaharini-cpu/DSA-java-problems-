import java.util.Scanner;
class pattern5 
{
	public static void main(String[] args) 
	{
		Scanner hema =new Scanner(System.in);
		System.out.println("enter the n:");
		int n=hema.nextInt();
		pattern1(n);
		
	}
		static void pattern1(int n){
			for(int row=0;row<n;row++){
				// no.of rowss for the line
				for(int col=0;col<=row;col++){
					//no.of rows=no.of cols
				
		System.out.print("* ");
	}
	System.out.println( );
}
		}
		
		if(row>n){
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
