public class Regex {
  public static void main(String[] args) {
    String s = "a";
    System.out.println(s.matches("."));//any character

    //regex -> means regular expressions.

    String s1 = "a";
    System.out.println(s1.matches("[abc]"));//matches exactly one character from give set
    System.out.println(s1.matches("[abc][vz]"));//1st character must be a or b or c and 2ns character must be v or z.
    System.out.println(s1.matches("[^abc]"));//not abc.
    System.out.println(s1.matches("A|B")); //matches A or B.
    System.out.println(s1.matches("[a-z1-7]"));//any lowercase and any digit 1 to 7.
    System.out.println(s1.matches("XY"));// match exact sequences. do not match ZX and XYZ

  }
}
