class frequency 
{
	public static void main(String[] args) 
	{
		String s="hemaharini";
		System.out.println(s);
		frequency(s);
	}
	public static void frequency(String s){
		char[]a=s.toCharArray();
		for(int i=0;i<a.length;i++){
			if(a[i] ==' '){
				continue;
			}
			int count=1;
			for(int j=i+1;j<a.length-1;j++){
				if(a[i]== a[j]){
					count++;
					a[j]=' ';
				}
			}
		
	
					System.out.println(a[i]+" "+count);
}
}
}