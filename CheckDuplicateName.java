import java.io.*;

public class CheckDuplicateName
{   
    public static void main(String[] A) 
    {
        try
        {
            File fobj = new File("Demo.txt");
            if(fobj.exists())
            {
                System.out.println("File is already existing");
            }
            else
            {
                fobj.createNewFile();
                System.out.println("File created successfully");
            }
            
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
