//queue using linked list
  //insertion : rear
  //deletion : front
  //fifo(first in first out)
  //time complexity:
  //enque:o(1)
  //deque:o(1)
  //peek:o(1)
  //display:o(1)
  //isEmpty:o(1)
  //space compelexity:one node uses o(1) space therefore total space used iso(n)

public class QueueUsingLL
{
  //initialy queue has no nodes
  //hence, front=null, rear = null
  //front pts to 1st node
  //rear pts to last node
  Node front;
  Node rear;

  QueueUsingLL()
  {
    front = null;//for safety you do this though java has already set these to null
    rear = null;
  }

  //isempty()
  public boolean isEmpty()
  {
    return front == rear;
  }

  //enqueue()
  public void enqueue(int value)
  {
    //step1 create a new node
    Node newNode = new Node(value);

    //step2 : check if the queue is empty
    if(isEmpty())
    {
      front = newNode;
      rear = newNode;
    }

    //step 3: queue already has ndoes
    else{
      rear.next = newNode;//connect last to newnode
      rear = newNode;//move rear
    }

    System.out.println(value + "inserted");
  }

  //dequeue()
  public int dequeue()
  {
    //step 1 : check is empty
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return -1;
    }
    
    //step2 : store deleted value
    int value = front.data;

    //step3 : move front
    front = front.next;

    //step4 : if(queue became empty, rear also should become null)
    if(front == null)
    {
      rear = null;
    }

    //return delete value
    return value;
  }

  //peek() //front()
  public int peek()
  {
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return -1;
    }
    return front.data;
  }

  //display()
  public void display()
  {
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return ;
    }
    Node temp = front;
    while(temp != null)
    {
      System.out.println(temp.data);
      if(temp.next != null)
      {
        System.out.println("->");
      }
      temp = temp.next;
    }
    System.out.println("<--rear");
  }
}
