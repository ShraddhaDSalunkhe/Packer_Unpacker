import java.io.*;
import java.util.*;

public class DeleteFileX
{   
    public static void main(String[] A) 
    {
        File fobj = null;
        boolean bRet = false;
        String Fname = null;
        Scanner sobj = null ;
        sobj = new Scanner(System.in);
        Fname = sobj.nextLine();
        
        try
        {
            fobj = new File(Fname);
            bRet = fobj.exists();
            
            if(bRet == true)
            {
                fobj.delete();
                System.out.println("File deleted successfully ");
            }
            else
            {
                
                System.out.println("There is no such file ");
            }
            
        }
        catch(Exception eobj)
        {
            System.out.println(eobj);
        }
    }
}
