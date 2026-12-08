//circular queue using  Array
//approach:
//1.one array loaction is always left empty-- sacrifice
//boz : to avoid embiguity of empty or full
//2. front points to the empty location bfr the first element(front = 0)
//3. rear pts to the last inserted elmements
//empty cond: front == rear;
//full cond: (rear + 1) % size == front
//bcoz one loc is always empty, an array of size n can hold n-1 elements
//time complexity: O(1) for all operations, enqueue --o(1), dequeue -- O(1)
//space complexity: O(n) for array of size n

public class Circularqueue 
{
  int size;
  int front;
  int rear;
  int arr[];

  //constructor - creates a circulr queue
  //intially : front  = 0, rear =0;
  //queue is empty bcoz front == rear

  public Circularqueue(int size)
  {
    this.size = size;
    arr = new int[size];
    front = 0;
    rear = 0;
  }

  //check if queue is empthy
  //queue becomes full when next posn of rear becomes front
  public boolean isFull()
  {
    return (rear + 1 ) % size == front;
  }

  //check if empty
  //queue is empty when front == rear

  public boolean isEmpty()
  {
    return front ==rear;
  }

  //insert element --enqueue
  //step:
  //1. check if queue is full
  //2. move rear one step
  //3.insert element
  public void enqueue(int data)
  {
    if(isFull())
    {
      System.out.println("Queue is full");
      return;
    }
    rear = (rear + 1) % size;
    arr[rear] = data;
  }

  //remove element --dequeue
  //step:
  //1.check if quueue is empty
  //2.move front one step
  //3.return the element
  public int dequeue()
  {
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return-1;
    }
    front = (front + 1) % size;
    return arr[front];
  }

  //return front element
  public int peek()
  {
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return -1;
    }
    return arr[(front +1)% size];
  }

  //display the queue
  public void display()
  {
    if(isEmpty())
    {
      System.out.println("queue is empty");
      return;
    }
    int i = (front + 1) % size;
    do
    {
      System.out.print(arr[i] + " ");
      i = (i + 1) % size;
    }
    while(i != (rear + 1) % size);
    System.out.println();
  }
}
