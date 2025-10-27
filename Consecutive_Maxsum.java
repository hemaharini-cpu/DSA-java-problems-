class Consecutive_Maxsum 
{
	 public static void main(String[] args) {
        int[] arr = {1, 7, 3, 9, 2, 5};
int max=pairs(arr,0,Integer.MIN_VALUE);
System.out.println(max);

	}
	public static int pairs(int[]arr,int i,int max){
		if(i>=arr.length-1){
			return max;
		}
		int sum=arr[i]+arr[i+1];
      
		  System.out.println("(" + arr[i] + "," +arr[i+1] +")" + "=" + sum);
		  
		  if(sum> max){
			  max=sum;
		  }
		  
		return pairs(arr,i+1,max);
		  
        }
    }


