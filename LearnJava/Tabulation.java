public class Tabulation
{

  //fibonaci using tabulation
  public static int fibTabulation(int val)
  {
    if( val<= 1)
    {
      return val;
    }

    int dp[] = new int[val + 1];
    dp[0] = 0;
    dp[1] = 1;
    for (int i = 2; i <= val; i++)
    {
      dp[i] = dp[i - 1] + dp[i - 2];
    }
    return dp[val];
  }

  //climbing the strais using tabulation
  public static int climbStairsTabulation(int n)
  {
    if(n <= 1) return 1;
    int dp[] = new int[n+1];
    dp[0] = 1;
    dp[1] = 1;
    for(int i = 2; i <= n; i++)
    {
      dp[i] = dp[i-1] + dp[i-2];
    }
    return dp[n];
  }

  //there is an integer array which has values from 0 to  n and 
  // max val is n and the number are not sorted.
  //  write a funcation to print all the duplicates values int array form in tc of O(n) 
  // without using dictionary and without using any extra space.

  //using cyclic sort to print duplicates in an array of size n with values from 0 to n
  public static void printDuplicates(int[] arr)
  {
    int n = arr.length;
    int i = 0;

    while(i < n)
    {
      int correctIndex = arr[i];
      if(arr[i] != arr[correctIndex])
      {
        int temp = arr[i];
        arr[i] = arr[correctIndex];
        arr[correctIndex] = temp;
      }
      else
      {
        i++;
      }
    }

    for(int j = 0; j < n; j++)
    {
      if(arr[j] != j && arr[j] == arr[arr[j]])
      {
        System.out.print(arr[j] + " ");
      }
    }
    System.out.println();
  }

  //another method to print duplicates in an array of size n with values from 0 to n
  public static int printDuplicates2(int[] arr)
  {
    int n = arr.length;
    int [] arr1 = new int[n];
    for(int i = 0; i <n; i++)
    {
      arr1[arr[i]] = arr1[arr[i]] + 1;
    }
    for(int i = 0; i <n ; i++)
    {
      if(arr1[i] > 1)
      {
        System.out.print(i + " ");
      }
    }
    return 0;
  }


  //using the boolean array to print duplicates in an array of size n with values from 0 to n
  public static boolean printDuplicates3(int[] arr)
  {
    int n = arr.length;
    boolean[] bol = new boolean[n];
    for(int i = 0; i < n; i++)
    {
      if(bol[arr[i]] == true)
      {
        System.out.print("\n using the boolean array :" + arr[i] );
      }
      else
      {
        bol[arr[i]] = true;
      }
    }
    return false;
  }

  //get the indexof its value example if the value is  2 
  // then go to index 2 and turn it value into negative and 
  // if the value is already negative then it is a duplicate value. 
  //without using any class method without using abs();
  public static void printDuplicates4(int[] arr)
  {
    for(int i = 0; i< arr.length; i++)
    {
      if(arr[arr[i]] < 0)
      {
        System.out.print("\n Duplicate value is: " + arr[i]);
      }
      else{
        int index = arr[i];
        arr[index]= arr[index]*-1;
      }
    }
  }
  public static void main(String[] args)
  {
    System.out.println(fibTabulation(6));
    System.out.println(climbStairsTabulation(6));
    int[] arr = {1, 2, 3, 0, 5, 6, 7, 8, 9,4, 10, 1, 2, 3};
    printDuplicates(arr);
    printDuplicates2(arr);
    printDuplicates3(arr);
    printDuplicates4(arr);
  }
}
