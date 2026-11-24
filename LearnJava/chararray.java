// import java.util.Arrays;
// import java.util.Scanner;

public class chararray
{
    public static void printDefaultvalue(char[] arr)
    {
        
        for(int i = 0; i <arr.length; i++)
        {
            System.out.print((int)(arr[i]));
        }
        System.out.println();
    }

    public static void printChar(char [] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    public static void printCharLength(char[] arr)
    {
        System.out.println(arr.length);
    }

    public static void printAsciiValue(char[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] );
        }
        System.out.println();
    }

    public static void partialInitilization(char[] arr)
    {
        for(int  i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]);
        }
        System.out.println();
    }

    public static void printString(String name)
    {
        System.out.println(name);   
        System.out.println(name.length());   
    }

    //print char at even index
    public static void charAtEvenIndex(char[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(i % 2 == 0)
            {
                System.out.println(arr[i]);
            }
        }
        System.out.println();
    }

    //string version print char at even indices
    public static void stringEvenIndices()
    {
        String str = "name";
        for(int i = 0; i < str.length(); i++)
        {
            System.out.println("index" + i+ ": " + str.charAt(i));
        }
        System.out.println();
    }

    //print char if thr string length is odd, otherwise print two middle character
    public static void middleChar()
    {
        char[] ch = {'A','B','C','D'};
        if(ch.length % 2 == 1)
        {
            System.out.println(ch[ch.length / 2]);
        }
        else{
            System.out.println(ch[ch.length/2-1] + " " + ch[ch.length/2]);
        }

    }

    //for string print middle
    public static void middleString()
    {
        String str = "praveenkumar";
        if(str.length() % 2 == 1)
        {
            System.out.println(str.charAt((str.length()/2)));
        }
        System.out.println(str.charAt((str.length()/2-1)) + " " +(str.charAt(str.length()/2) ));
    }


    //print odd indexed char
    public static void oddIndexedChar()
    {
        char[] ch = {'A','B','C','D'};
        for(int i = 0; i < ch.length; i++)
        {
            if(i % 2 != 0)
            {
                System.out.print(ch[i]+ " ");
            }
        }
        System.out.println();
    }

    //print od indexed string
    public static void oddIndexedString()
    {
        String str ="kumar";
        for(int i = 0; i < str.length(); i++)
        {
            if(i % 2 != 0)
            {
                System.out.print(str.charAt(i) + " ");
            }
        }
        System.out.println();
    }

    //print ASCI value of digit from 0 to 9 in char
    public static void printASCIIDigits()
    {
        for(char ch = '0'; ch <= '9'; ch++)
        {
            System.out.println(ch + " = " + (int)ch);
        }
    }

    //print ASCI value of digit from 0 to 9
    public static void printStringASCIIDigits()
    {
        String str="0123456789";
        for(int i = 0 ; i < str.length(); i ++)
        {
            char ch = str.charAt(i);
            System.out.println(ch + "= " + (int)ch);

        }

    }


    //count vowels in char
    public static void countVowelsChar()
    {
        char[] ch = {'P', 'r', 'a', 'v', 'e', 'e', 'n'};

        int count = 0;

        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' ||
            ch[i] == 'o' || ch[i] == 'u' ||
            ch[i] == 'A' || ch[i] == 'E' || ch[i] == 'I' ||
            ch[i] == 'O' || ch[i] == 'U')
            {
                count++;
            }
        }

        System.out.println("Vowel count: " + count);
    }
    // count vowles in string
    public static void countVowelsString()
    {
        String str = "Praveen";

        int count = 0;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u' ||
            ch == 'A' || ch == 'E' || ch == 'I' ||
            ch == 'O' || ch == 'U')
            {
                count++;
            }
        }

        System.out.println("Vowel count: " + count);
    }

    //count upper case letter
    public static void countUppercaseChar()
    {
        char[] ch = {'P', 'r', 'A', 'v', 'E', 'e', 'N'};

        int count = 0;

        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] >= 'A' && ch[i] <= 'Z')
            {
                count++;
            }
        }

        System.out.println("Uppercase count: " + count);
    }

    //count digit
    public static void countDigitChar()
    {
        char[] ch = {'P', 'r', '2', 'v', '5', 'e', '9'};

        int count = 0;

        for(int i = 0; i < ch.length; i++)
        {
            if(ch[i] >= '0' && ch[i] <= '9')
            {
                count++;
            }
        }

        System.out.println("Digit count: " + count);
    }

    // Count special characters in a char array
    public static int countSpecialChar()
    {
        char[] ch = {'A', '@', 'B', '#', 'p', '*', 'g'};

        int count = 0;

        for(int i = 0; i < ch.length; i++)
        {
            if(!((ch[i] >= 'A' && ch[i] <= 'Z') ||(ch[i] >= 'a' && ch[i] <= 'z') || (ch[i] >= '0' && ch[i] <= '9') || (ch[i] == ' ')))
            {
                count++;
            }
        }
        return count;
    }

    //Count special characters in a string array
    public static int countSpecialStr()
    {
        String str = " pra@ven^ku*amr&";
        int count = 0;
        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            if(!((ch >= 'A' && ch <= 'Z') ||(ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9') || (ch == ' ')))
            {
                count++;
            }
        }
        return count;
    }

    //count occurences
    public static char findLargestChar()
    {
        char[] ch = {'A', 'Y', 't', 'z', 'p', 'O', 'g'};
        char largest = ch[0];

        for(int i = 0; i < ch.length; i ++)
        {
            
            if(largest < ch[i])
            {
                largest = ch[i];
            }
        }
        System.out.println("find Largest char");
        return largest;
    }

    //replace vowles with star
    // public static String replaceVowles()
    // {
    //     String str = " praveenkuamr";
    //     String result ="";
    //     for(int i = 0; i <str.length();i++)
    //     {
    //         char ch = str.charAt(i);
    //         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
    //             ch == 'A' || ch == 'E' || ch == 'I' ||ch == 'O' || ch == 'U')
    //         {
    //             ch = '*';
    //         }
    //     }
    //     return str;
    // }

    //string in-built method
    //converts string to char Array
    //String is immutable but char Array is mutable
    //Synatx : char[] arr = str.toCharArray()
    public static void demoToCharArray()
    {
        String name = "Algorithms";
        char[] ch = name.toCharArray();
        System.out.println("char array: ");
        for(char arr : ch)
        {
            System.out.println(arr);
        }
        System.out.println();
    }

    //equals()
    // this compares two string for exact equality
    //actually this compares content
    //syntax: str.equals(str2);
    public static void demoEquals()
    {
        String str1 = "java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str3));
        System.out.println(str1.equals(str2));
    }

    //equalsIgnoreCase() -- ignore case sensitive letter
    //compare two strings ignoring case

    public static void demoEqualsIgnoreCase()
    {
        String str1 = "java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str3));
        System.out.println(str1.equals(str2));
    }

    //compareTo() -- it will compare  two string lexicography

    // how compareto() work
    //-> comapre to  l to r
    //-> stop if diff char found
    //-> count if same class found
    // -> if all chars match &  but one ends  then sub happens
    
    public static void main(String[] args) {
        char[] ch = new char[5];
        printDefaultvalue(ch);

        char[] temp = {'A','S','P','A'};
        printChar(temp);
        printCharLength(temp);

        char[] num = {65,66,67,68,94};
        printAsciiValue(num);

        char[] temp1 = new char[5];
        temp1[0] = 'A';
        temp1[1] = 'B';
        partialInitilization(temp1);

        String name ="PraveenKumar";
        printString(name);

        //print text as it is
        char[] print = {'A','B','C'};
        System.out.println(print);

        //string also prints text as it is
        String pp = "string";
        System.out.println(pp);

        //int array gives address as per the dising by java develpoer
        int[] number = {1,2,3};
        System.out.println(number);

        char ch1 = 'A';
        System.out.println((char) (ch1 + 1));
        char ch2 = 'B';
        System.out.println((char)(ch2-1));


        //capital to small
        char ch3 = 'G';
        System.out.println((char)(ch3+32));

        //small to big
        char ch4= 'g';
        System.out.println((char)(ch4-32));


        //is upper case letter
        char ch5 = 'A';
        if(ch5 >='A' && ch5 <= 'Z')
        {
            System.out.println("is upper case");
        }
        else{
            System.out.println("is lower case");
        }

        //print char at even index
        char[] arr = {'W','j','K','v'};
        charAtEvenIndex(arr);

        stringEvenIndices();

        middleChar();
        middleString();
        oddIndexedChar();
        oddIndexedString();

        printASCIIDigits();

        printStringASCIIDigits();

        countVowelsChar();
        countVowelsString();
        countUppercaseChar();
        countDigitChar();

        System.out.println(countSpecialChar());
        System.out.println(countSpecialStr());
        System.out.println(findLargestChar());
        demoToCharArray();

    }
}
