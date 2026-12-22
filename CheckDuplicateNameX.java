import java.io.*;

public class CheckDuplicateNameX
{   
    public static void main(String[] A) 
    {
        try
        {
            File fobj = new File("Demo.txt");
            boolean bRet = false;
             bRet = fobj.exists();
            
            if(bRet == true)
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
