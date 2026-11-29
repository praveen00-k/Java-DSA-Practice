import java.security.PublicKey;

public class TreeSoultion
{
  public static void main(String[] args)
  {
      TreeNode root = createABinaryTree();

      //ordercall method
      treeTraverse();

      System.out.println();
      //to count total nodes
      int total = getCountOfNodes(root);
      System.out.println("totalCount:" + total);

      int totalBadCount = getCountOfNodesBadCount(root);
      System.out.println("totalCountBadCount:" + totalBadCount);

      //find key
      System.out.println(findkey(root, 10));

      //max value
      System.out.println(maxValueIntree(root));
      
      
  }
  public static void treeTraverse()
  {
    TreeNode root = createABinaryTree();
    //printTreeBadCode(root);
      System.out.println("\ninorder: ");
      InOrderPrintTree(root);
      System.out.println("\npreOrder: ");
      preOrderPrintTree(root);
      System.out.println("\npostOrder: ");
      postOrderPrintTree(root);
  }

  public static  TreeNode createABinaryTree()
  {
    TreeNode root = new TreeNode(10);
    //method 1:
      // TreeNode leftChild = new TreeNode(20);
      // TreeNode rightChild = new TreeNode(30);
      // root.left =leftChild;
      // root.right =rightChild;

      //method 2:

      //children of root -1 st  generation 1st level
      root.left = new TreeNode(20);
      root.right = new TreeNode(30);

      //2nd generation
      //children of first left child of root
      root.left.left = new TreeNode(40);
      root.left.right = new TreeNode(50);

      //children of first rigth child of root
      root.right.left = new TreeNode(90);
      root.right.right = new TreeNode(500);

      return root;
  }

  public static void printTreeBadCode(TreeNode root)
  {
    System.out.println(root.data);
    
    System.out.println(root.left.data);
    System.out.println(root.right.data);
    
    System.out.println(root.left.left.data);
    System.out.println(root.left.right.data);
    
    System.out.println(root.right.left.data);
    System.out.println(root.right.right.data);
    System.out.println();

  }
    public static void InOrderPrintTree(TreeNode root)
  {
    if(root == null)
      return ;

    InOrderPrintTree(root.left);
    System.out.println(root.data);
    InOrderPrintTree(root.right);
    
  }

  public static void preOrderPrintTree(TreeNode root)
  {
    if(root == null)
      return ;

    System.out.println(root.data);
    preOrderPrintTree(root.left);
    preOrderPrintTree(root.right);

  }
  public static void postOrderPrintTree(TreeNode root)
  {
    if(root == null)
      return ;

    postOrderPrintTree(root.left);
    postOrderPrintTree(root.right);
    System.out.println(root.data);
    
  }

  public static int getCountOfNodesBadCount(TreeNode root)
  {
    if(root == null)
      return 0;
    int leftCount = getCountOfNodesBadCount(root.left);
    int rigthCount = getCountOfNodesBadCount(root.left);
    int myCount = 1;

    int totalCount = myCount + leftCount + rigthCount;

    return totalCount;
  }

  public static int getCountOfNodes(TreeNode root)
  {
    if(root == null) return 0;
    return getCountOfNodes(root.left) + getCountOfNodes(root.right) + 1;
  }


  //find key return true or false
  public static boolean findkey(TreeNode root, int val)
  {
    if(root == null)
      return false;
    if(root.data == val)
    {
      return true;
    }
    boolean isInLeft = findkey(root.left, val);
    boolean isInright = findkey(root.right, val);
    boolean isPresent = isInLeft || isInright;
    return isPresent;
  }

  //max value
  public static int maxValueIntree(TreeNode root)
  {
    if(root == null) return Integer.MIN_VALUE;

    int leftMax = maxValueIntree(root.left);
    int rightMax = maxValueIntree(root.right);
    int max = Math.max(leftMax, rightMax);
    max = Math.max(max,root.data);
    return max;







    // int max = root.data;
    // if(root.left != null)
    //   max = Math.max(max, maxValueIntree(root.left));
    // if(root.right != null)
    //   max = Math.max(max, maxValueIntree(root.right));
    // return max;
  }
}

