class Node {
  int data;
  Node next;

  Node(int data)
  {
    this.data = data;
    this.next = null;
  }
}

class StackLL
{
  Node top;

  StackLL()
  {
    top = null; // no node is created
  }

  //push()
  public void push(int value)
  {
    Node newNode = new Node(value);// created a node that should be inserted

    newNode.next = top;//it hold heads address
    top = newNode;// head is now pointing to new node head 
    System.out.println(value + " pushed");
  
  }

  //pop()
  public int pop()
  {
    if(isEmpty())
    {
      System.out.println("stack is empty");
      return -1;
    }
    int value = top.data;//store value before deleting so that v dont loss it.
    top = top.next;//this deltes first values
    return value;//tempo v had stored value in value variable which was deleted
  }

  //peek(top element)
  public int peek()
  {
    if(isEmpty())
    {
      System.out.println("stack is empty");
      return -1;
    }
    return top.data;//30 is here becoz 40 was deleted
  }

  //peek at position
  //posn starts from 1 (top == posn 1)
  public int peek(int position)
  {
    if(position <= 0)
    {
      System.out.println("invalid position");
      return -1;
    }

    Node temp = top;

    int count = 1;
    while(temp != null && count < position)
    {
      temp = temp.next;
      count++;
    }

    if(temp == null)
    {
      System.out.println("position does not exist");
      return -1;
    }

    return temp.data;
  }

  //isEmpty()
  public boolean isEmpty()
  {
    return top == null;
  }

  public void display()
  {
    if(isEmpty())
    {
      System.out.println("stack is empty");
      return ;
    }
    System.out.println("top");
    
    Node temp = top;
    while (temp != null)
    {
      System.out.println("temp data");
      System.out.println("_______");
      temp = temp.next;
    }
  }
}