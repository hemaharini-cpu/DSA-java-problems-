class ConsecutiveArray 
{
	public static void main(String[] args) {
        int[] arr = {1, 7, 3, 9, 2, 5};
pairs(arr,0);


	}
	public static void pairs(int[]arr,int i){
		if(i>=arr.length-1){
			return;
		}
		int sum=arr[i]+arr[i+1];
      
		  System.out.println("(" + arr[i] + "," +arr[i+1] +")" + "=" + sum);
		  
		  pairs(arr,i+1);
		  
        }
    }

