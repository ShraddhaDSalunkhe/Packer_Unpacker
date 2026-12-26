import java.io.*;
import java.util.*;

class FileExist
{   
    public static void main(String A[]) 
    {   
        String Fname = null;
        File fobj = null;
        
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the file name : ");
        Fname = sobj.nextLine();
        fobj = new File(Fname);

        if(fobj.exists())
        {
            System.out.println("File Name : "+Fname);
            System.out.println("File path :  "+fobj.getAbsolutePath());
            System.out.println("File Size : "+fobj.length());
        }
        else
        {
           System.out.println("There is no such file ");
        }
    
    }      
}
