class sequentialorder 
{
	public static void main(String[] args) 
	{
		        int []a={89,97987,-2,-1,78,79,676};
   
  
   boolean flag=false;
  for(int i=0;i<a.length-1;i++){
	 
	  if(a[i]>a[i+1]){
		 flag=true;
		  System.out.println("it is not seq");
		 
		  break;
	  }
  }
		if(!flag){
			
			System.out.println("there is  seq");
			
		
  }
	}
}
