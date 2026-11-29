public class MainStackLL
{
  public static void main(String[] args)
  {
    StackLL stack = new StackLL();
    System.out.println("_______________");
    System.out.println("initialy");
    System.out.println("_______________");

    stack.display();
    System.out.println();
    System.out.println("is empty " + stack.isEmpty());

    System.out.println("_______________");
    System.out.println("push ops");
    System.out.println("_______________");

    stack.push(10);
    stack.push(20);
    stack.push(30);
    stack.push(40);
    stack.push(50);

    System.out.println();

    stack.display();

    System.out.println("_______________");
    System.out.println("peek top element");
    System.out.println("_______________");

    System.out.println("top element " + stack.peek());

    System.out.println("_______________");
    System.out.println("peek top position");
    System.out.println("_______________");

    System.out.println("posn 1: " + stack.peek(1));
    System.out.println("posn 2: " + stack.peek(2));
    System.out.println("posn 3: " + stack.peek(3));
    System.out.println("posn 4: " + stack.peek(4));
    System.out.println("posn 5: " + stack.peek(5));
    System.out.println("posn 6: " + stack.peek(6));

    System.out.println("_______________");
    System.out.println("pop operation");
    System.out.println("_______________");

    System.out.println("poped element: " + stack.pop());
    System.out.println();

    stack.display();

    System.out.println("_______________");
    System.out.println("top after pop");
    System.out.println("_______________");

    System.out.println("top element: " + stack.peek());

    System.out.println("_______________");
    System.out.println("pop remaining elements");
    System.out.println("_______________");

    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());
    System.out.println(stack.pop());

    System.out.println();
    stack.display();
    System.out.println();

    System.out.println("isempty :" + stack.isEmpty());
    System.out.println();
    System.out.println("try one more pop");
    System.out.println(stack.pop());
    System.out.println();
    System.out.println("try peek on empty stack");
    System.out.println(stack.peek());

  }
  

}
