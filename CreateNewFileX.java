import java.io.*;

public class CreateNewFileX
{
    public static void main(String A[]) throws IOException
    {
        File fobj = new File("Demo.txt");

        fobj.createNewFile(); //Exception
        
    }
    
}
