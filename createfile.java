import java.io.File;
import java.io.IOException;
class createfile
{
	public static void main(String[] args) 
	{
		try{
			File myobj =new File("D:\\Hemaharini\\createfile.txt");
			if(myobj.createNewFile()){
				System.out.println("file is created: "+myobj.getName());
			}
			else{
				System.out.println("file is already exists");
			}
		}
			catch(IOException e){
				System.out.println("an error occured");
				e.printStackTrace();
			}

	}
}
	
