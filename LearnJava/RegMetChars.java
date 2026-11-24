public class RegMetChars {

  // 1st method (\d) --matches one digit
  public static void matchOneDigit()
  {
    String s ="8";
    System.out.println(s.matches("\\d"));
    System.out.println("A".matches("\\d"));
        System.out.println();
  }
  // 2nd method (\w) --matches one word characters
  public static void matchOneWordChar()
  {
    System.out.println("9".matches("\\w"));
    System.out.println("A".matches("\\w"));
    System.out.println("@".matches("\\w"));
    System.out.println("_".matches("\\w"));
        System.out.println();
  }
  // 3rd method (\D) --Non digit matching
  public static void NonDigitmatch()
  {
    System.out.println("A".matches("\\D"));
    System.out.println("5".matches("\\D"));
    System.out.println();
        System.out.println();
  }
  // 4th method (\s) --matches one hite space char
  public static void matchSpace()
  {
    System.out.println(" ".matches("\\s"));
    System.out.println("A".matches("\\s"));
        System.out.println();
  }
  // 5th method (\S) --matches any no space char
  public static void matchNoSpace()
  {
    System.out.println(" ".matches("\\S"));
    System.out.println("A".matches("\\S"));
        System.out.println();
  }
  // 6th method (\W) --matches special character(non word characters)
  public static void NonMatchWord()
  {
    System.out.println("9".matches("\\w"));
    System.out.println("A".matches("\\w"));
    System.out.println("@".matches("\\w"));
    System.out.println("p".matches("\\w"));
      System.out.println();
  }

  //Quantifiers -- tell how many chars to match

  //1. star quantifier --0 or more

  public static void starQuantifiers()
  {
    String s = "abcaa";
    String s1 = "";
    String s2 = "abc";
    System.out.println(s.matches("[abc]*"));
    System.out.println(s1.matches("[abc]*"));
    System.out.println(s2.matches("[abc]*"));
    System.out.println();
  }

  //2. plus(+) -check for one or more
  public static void plusQuantifiers()
  {
    String s = "abc";
    String s1 = "";
    String s2 = "abbbb";
    System.out.println(s.matches("[abc]+"));
    System.out.println(s1.matches("[abc]+"));
    System.out.println(s2.matches("[abc]+"));
    System.out.println();
  }
  //3. exact count({n}) 
  public static void exactCountQuantifiers()
  {
    String s = "abc";
    String s1 = "ab";
    String s2 = "abcd";
    System.out.println(s.matches("[abc]{3}"));
    System.out.println(s1.matches("[abc]{3}"));
    System.out.println(s2.matches("[abc]{3}"));
    System.out.println();
  }

  //4. {min , max} -- check within range
  public static void minMaxQuantifiers()
  {
    String s = "abccba";
    String s1 = "ab";
    String s2 = "abcc";
    System.out.println(s.matches("[abc]{3,7}"));
    System.out.println(s1.matches("[abc]{3,7}"));
    System.out.println(s2.matches("[abc]{3,7}"));
    System.out.println();
  }

  //5. Question marks --check for 0 or 1
  public static void questionQuantifiers()
  {
    String s = "ac";
    String s1 = "abc";
    String s2 = "abbc";
    System.out.println(s.matches("ab?c"));
    System.out.println(s1.matches("ab?c"));
    System.out.println(s2.matches("ab?c"));
    System.out.println(s2.matches("abb?c"));
    System.out.println(s1.matches("abb?c"));
    System.out.println(s.matches("abb?c"));
    System.out.println(s2.matches("ab?b?c"));
    System.out.println();
  }

  public static void main(String[] args) {

    //meta char
    System.out.println("meta char");
    System.out.println();
    matchOneDigit();
    matchOneWordChar();
    NonDigitmatch();
    matchSpace();
    matchNoSpace();
    NonMatchWord();

    //quantifires
    System.out.println("quantifires");
    System.out.println();
    starQuantifiers();
    plusQuantifiers();
    exactCountQuantifiers();
    minMaxQuantifiers();
    questionQuantifiers();
  }
}
