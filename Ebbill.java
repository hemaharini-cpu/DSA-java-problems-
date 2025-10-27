class Ebbill

{
	public static void main(String[] args) {
	int n=1799;
	
	
	
	   int one=n%10;
	   int ten=one+((n/10)%10)*10;
	   
	   int hun=((n/100)%10)*100;
	   	   int tho=((n/1000)%10)*1000;
	  int res2=tho+hun;

System.out.println(tho+"+"+ hun +"+"+ ten);
	
	int unit=1;
	

int unit_hun=((res2<=200)?res2*10:(res2>200)?res2*15:res2*5);
int unit_ten=((ten<=100)?ten*5:ten*0);
System.out.println(unit_hun+unit_ten);

	}
}