import java.io.*;

public class CreateNewFileXX
{   
    public static void main(String[] A) 
    {
        try
        {
            File fobj = new File("Demo.txt");
            fobj.createNewFile();
        }
        catch(IOException iobj)
        {
            System.out.println(iobj);
        }
        catch(Exception eobj)
        {
            System.out.println(eobj);
        }
    }
}
