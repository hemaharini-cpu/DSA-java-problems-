import java.util.Arrays;
class Anagram{
	public static void main(String[] args) 
	{
		String s="racE";
		String s1="care";
		boolean res=Anagram(s,s1);
		System.out.println(res);
	}
	public static boolean Anagram(String s,String s1){
		s=s.toUpperCase();
		s1=s1.toUpperCase();
		char[]a=s.toCharArray();
		char[]b=s1.toCharArray();
		Arrays.sort(a);
		Arrays.sort(b);
		System.out.println((a));
		System.out.println((b));
		 String str=new String(a);
		String str1=new String(b);
		return str.equals(str1);
	}
}
