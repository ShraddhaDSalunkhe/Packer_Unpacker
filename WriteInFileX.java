import java.io.*;

public class WriteInFileX
{   
    public static void main(String A[]) throws IOException
    {   
         
        {
            FileWriter fwobj = new FileWriter("Demo.txt");
            fwobj.write("Jay Ganesh...");
            fwobj.close();
        }
        
    }
}
