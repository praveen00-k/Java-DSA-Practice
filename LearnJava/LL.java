public class LL {

  private Node head;
  private Node tail;
  private int size;
  public LL(){
    this.size = 0;
  }


  //create or insertion at the 1st
  public void insertFirst(int val)
  {
    Node node = new Node(val);
    node.next = head;
    head = node;

    if( tail == null)
    {
      tail = head;
    }
    size += 1;
  }

  //insertion at the last
  public void insertAtLast(int val)
  {
    if(tail == null)
    {
      insertFirst(val);
      return ;
    }

    Node node = new Node(val);
    tail.next = node;
    tail = node;
  }

  //insertion at the nth position
  public void insertAtIndex(int val, int index)
  {
    if( index==0)
    {
      insertFirst(val);
      return;
    }

    if(index == size)
    {
      insertAtLast(val);
      return;
    }
    Node temp = head;
    for(int i = 1 ; i < index; i++)
    {
      temp = temp.next;
    }
    Node node = new Node(val, temp.next);
    temp.next = node;
    size++;
    
  }


  // display of the linked list
  public void display()
  {
    Node temp = head;
    while(temp != null)
    {
      System.out.print(temp.value + " -> ");
      temp = temp.next;
    }
    System.out.print("End");
  }
  private class Node{
    int value;
    Node next;

    public Node(int value)
    {
      this.value = value;
    }

    public Node(int value, Node next)
    {
      this.value = value;
      this.next = next;
    }
  }
}
