class avg_marks 
{
		public static void main(String[]args){
	int[]a={90,24,32,35,89,54};
	int avg=0;
	int sum=0;
	int count=0;
	for(int i=0;i<a.length;i++){
	 count=a.length;
	sum+=a[i];
	}
	avg=sum/count;
	System.out.println(count+"it is count");
	System.out.println(sum+"it is sum");
	System.out.println(avg+"average");
	for(int j=0;j<a.length;j++){
	if(avg == a[j]){
		System.out.println( a[j]+"it is exactly average");
	}	
	if(avg<a[j]){
		System.out.println(a[j]+"it is above avg");
	}
	if (avg> a[j])
	{
		System.out.println(a[j]+"it is below avg");
	}
	
		
	}
}
}

