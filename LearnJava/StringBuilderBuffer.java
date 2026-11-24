public class StringBuilderBuffer {

  //1. append() -- add text at the end
  public static void stringAppend()
  {
    StringBuilder sb = new StringBuilder("Java");
    sb.append(" programming");
    System.out.println("append:" + sb);
  }

  //2. insert() -- insert text at specified index
  public static void stringInsert()
  {
    StringBuilder sb = new StringBuilder("Java");
    sb.insert(1,"a");
    System.out.println("insert: " + sb);
  }
  //3. delete() -- delete char from begin to end-1
  public static void stringDelete()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.delete(4,16);
    System.out.println("delete: " + sb);
  }
  //4. replace() -- delete char from begin to end-1
  public static void stringReplace()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.replace(0,4,"python");
    System.out.println("replace:" + sb);
  }
  //5. reverse() 
  public static void stringReverse()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.reverse();
    System.out.println("reverse: " + sb);
  }
  //6. capacity() 
  public static void stringCapacity()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.capacity();
    System.out.println("capacity: " +  sb);
  }
  //7. ensurecapacity() -
  public static void stringEnsureCapacity()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.ensureCapacity(50);
    System.out.println("ensurecapacity: " +  sb);
  }
  //8. setCharAt() 
  public static void setCharacterAt()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.setCharAt(0,'k');
    System.out.println("SetcharAt: " +  sb);
  }
  //9. setLength() 
  public static void setLendgth()
  {
    StringBuilder sb = new StringBuilder("Java programming");
    sb.setLength(7);
    System.out.println("setLength: " +  sb);
  }
  //10. substring();
  public static void substring()
  {
      StringBuilder sb = new StringBuilder("Java Programming");

      System.out.println(sb.substring(5));
      System.out.println(sb.substring(0, 4));
  }
  //11. toString();
  public static void toStringMethod()
  {
      StringBuilder sb = new StringBuilder("Java Programming");

      String str = sb.toString();

      System.out.println(str);
  }

  //method for string buffer
  //1. append();
  
  //2. reverse();

  //question for homw work

  //1. extract username and domain from ur email id.

  //2.check whether the give string is hexdeciaml or binary.

  //check whether the give string in data formate
  //i/p : 01/12/2000

  // remove all specail characters.
  // remove extra space
  // count words in a string
  public static void main(String[] args) {
    stringAppend();
    stringInsert();
    stringDelete();
    stringReplace();
    stringReverse();
    stringCapacity();
    stringEnsureCapacity();
    setCharacterAt();
    setLendgth();
  }
}
