import java.io.*;
import java.util.*;

class CopyPasteFile
{   
    public static void main(String A[]) throws IOException
    {   
        String FnameSrc = null;
        String FnameDest = null;
        int iRet = 0;
        File fobj = null;
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;

        File fobjsrc = null;
        File fobjdest = null;
        
        System.err.println("Enter a source file Name ");
        Scanner sobj = new Scanner(System.in);
        FnameSrc = sobj.nextLine();
        fobjsrc = new File(FnameSrc);
        
        System.err.println("Enter a destination file Name ");
        FnameDest = sobj.nextLine();
        fobjdest = new File(FnameDest);
        
        fiobj = new FileInputStream(fobjsrc);
        foobj = new FileOutputStream(fobjdest);
        byte Buffer[] = new byte[100];
        
        String Data = "Marvellos Infosystems";
        byte Arr[] = Data.getBytes();

        if(fobj.exists())
        {
            String str = null;
            while((iRet = fiobj.read(Buffer))!= -1)
            {
                foobj.write(Buffer,0,iRet); //IMP
                
            }
            fiobj.close();
            foobj.close();
        }
        else
        {
           System.out.println("There is no such file ");
        }
    
    }      
}
