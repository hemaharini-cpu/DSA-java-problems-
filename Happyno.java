import java.util.Scanner;
class Happyno 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the n:");
		int n=sc.nextInt();
		Happyno(n);
	}
	public static void Happyno(int n){
		
		while(n!=1 && n!=4){
			int sum=0;
			while(n>0){
				int d=n%10;
				sum+=d*d;
				n/=10;
			}
			n=sum;
		}
		System.out.println(n);
		if(n==1)	
		System.out.println(n +"It is a happyno");
	
	else
		System.out.println("It is not a happyno");
	}
}

