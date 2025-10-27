import java.util.*;
class selectionsort 
{
	public static void main(String[] args) 
	{
		int[]a={23,4,56,67,34,32,90,1,8,70};
				System.out.println(Arrays.toString(a));
		selection(a);
		System.out.println(Arrays.toString(a));
	}
	public static void selection(int[]a){
		for(int i=0;i<a.length;i++){ 
			int start=i;  
			for(int j=i+1;j<a.length;j++){ 
				if(a[j]<a[start]){   
					start=j;    
				}
			}
			int temp=a[start];  
			
			a[start]=a[i]; 
			
			a[i]=temp;          
			
		}
	}

}
