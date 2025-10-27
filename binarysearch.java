import java.util.*;
class binarysearch 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		int[]a={12,34,78,89,90};
		System.out.println(Arrays.toString(a));
		System.out.println("enter the key");
		int key=sc.nextInt();
		boolean flag=binary(a,key);
		if(flag){
		System.out.println("present");
		}else{ 
			System.out.println("not present");
		}
	}
	public static boolean binary(int[]a, int key){
		int l=0;
		int h=a.length-1;
		
			
			while(l<=h){
				int m=(l+h)/2;
				if(key==a[m]){
				return true;
				}
				else if (key<a[m]){
					h=m-1;
					
				}
				else if(key>a[m]){
					l=m+1;
				}
				
			}
return false;
	}
	
	}
