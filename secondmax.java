class secondmax 
{
	public static void main(String[] args) {
	int a[]={23,5,6,7,2,34,7,0};
	minmax(a);
	}
	public static void minmax(int[]a){
	
	int max=Integer.MIN_VALUE;
	int secondmax=Integer.MIN_VALUE;
	for(int i=0;i<a.length;i++){
		
		if(max < a[i]){
			secondmax=max;
			max=a[i];
			
		}
		if(a[i] >secondmax && a[i]!=max){
			secondmax=a[i];
		}
		
	}
	System.out.println(max);
		System.out.println(secondmax);
	
	
	}
	}

