import java.util.*;

class StringUti
{
    int CountWords(String str)
    {
        str = str.trim();
        str = str.replaceAll("\\s+", " ");

        String Tokens[] = str.split(" ");

        return Tokens.length;
    }

    void DisplayWords(String str)
    {
        str = str.trim();
        str = str.replaceAll("\\s+", " ");

        String Tokens[] = str.split(" ");

        for(int i = 0; i < Tokens.length; i++)
        {
            System.out.println(Tokens[i]);
        }
    }
}

class FileManipulateEx
{
    public static void main(String A[])
    {
        String str = null;

        StringUti strobj = new StringUti();
        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter String : ");
        str = sobj.nextLine();

        iRet = strobj.CountWords(str);

        System.out.println("Number of words are : " + iRet);

        strobj.DisplayWords(str);
    }
}
