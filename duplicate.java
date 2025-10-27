import java.util.*;
class duplicate 
{

    public static void main(String[]args){
        int[]a ={4,1,2,1,2};
        singleNumber(a);
    }
    public static  int singleNumber(int[] a) {
		Arrays.sort(a);
		int res=0;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
            if(a[i]!=a[j]){
              res=a[i];  
            }
        }
        }
		System.out.println(res);
return res;
    }
}
