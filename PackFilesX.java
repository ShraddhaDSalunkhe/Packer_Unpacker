import java.io.*;
import java.util.*;

class program691
{   
    public static void main(String A[]) throws IOException
    {   
       Scanner sobj = new Scanner(System.in);
       String FolderName = null;
       String PackFileName = null;
       FileOutputStream foobj = null;
       FileInputStream fiobj = null;

       System.out.println("Enter folder Name :  ");
       FolderName = sobj.nextLine();
       
       System.out.println("Enter the name of packed folder :  ");
       PackFileName = sobj.nextLine();

       File fobjfolder = new File(FolderName);

       if((fobjfolder.exists())&&(fobjfolder.isDirectory()))
       {
         System.out.println("Folder exits  ");
         File fobjpack = new File(PackFileName);
         
         foobj = new FileOutputStream(fobjpack);
         
         File fArr[] = fobjfolder.listFiles();
         System.out.println("Number of files in folder  "+fArr.length);
         
         for(int i =0; i<fArr.length;i++)
         {
            fiobj = new FileInputStream(fArr[i]);
            
          //logic
         }
        }
       else
       {
        System.out.println("There is no such a folder  Untitled1:22  program685.java:22  Untitled1:22  program686.java:22  Untitled1:24  program687.java:24  Untitled1:29  program688.java:29  Untitled1:30  program689.java:30  Untitled1:35  program690.java:35  Untitled1:41 - program691.java:41");
       }
    
    }      
}
