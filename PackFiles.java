import java.io.*;
import java.util.*;

class program690
{   
    public static void main(String A[]) throws IOException
    {   
       Scanner sobj = new Scanner(System.in);
       String FolderName = null;
       String PackFileName = null;

       System.out.println("Enter folder Name :  ");
       FolderName = sobj.nextLine();
       
       System.out.println("Enter the name of packed folder :  ");
       PackFileName = sobj.nextLine();

       File fobjfolder = new File(FolderName);

       if((fobjfolder.exists())&&(fobjfolder.isDirectory()))
       {
         System.out.println("Folder exits  ");
         File fobjpack = new File(PackFileName); //packed file created
         
         File fArr[] = fobjfolder.listFiles();
         System.out.println("Number of files in folder  "+fArr.length);
         
         for(int i =0; i<fArr.length;i++)
         {
          //logic
         }
        }
       else
       {
        System.out.println("There is no such a folder ");
       }
    
    }      
}
