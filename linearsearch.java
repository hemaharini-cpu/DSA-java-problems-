import java.util.*;
class linearsearch 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int []a={10,20,45,56,78,24};
		System.out.println(Arrays.toString(a));
		System.out.println("enter the key");
		int key=sc.nextInt();
		String res=linear(a,key);
		System.out.println(res);
	}
	
	public static String linear(int[]a,int key){
		for(int i=0;i<a.length;i++){
			if(key==a[i]){
			
				return "key is found";
			}
		}
				return "key is not found";
			
		
	}
}
   