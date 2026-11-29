class QueueArray
{
    int size;
    int front;
    int rear;
    int[] queue;
    QueueArray(int size)
    {
      this.size = size;
      front = -1;
      rear = -1;
      queue = new int[size];
      }

      //enque()
      public void enqueue(int val)
      {
        if(isFull())
        {
          System.out.println("queue is full");
          return;
        }
        rear++;
        queue[rear] = val;
        System.out.println("value inserted: " + val);

      }

      //deque()
      public int dequeue()
      {
        if(isEmpty())
        {
          System.out.println("queue is full");
          return -1;
        }
        front ++;
        return queue[front];
      }

      //isempty
      boolean isEmpty()
      {
        return front == rear;
      }

      //isFull
      boolean isFull()
      {
        return rear == size-1;
      }

      //first()
      public int first()
      {
        if(isEmpty())
        {
          System.out.println("queue is empty");
          return -1;
        }
        return queue[front + 1];
      }

      //last()
      public int last()
      {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        return queue[rear];
      }
      //display
      public void display()
      {
        if(isEmpty())
        {
            System.out.println("the queue list is empty");
            return;
        }

        System.out.println("front");
        System.out.println();
        for(int i = front + 1 ;i <= rear; i++)
        {
            System.out.println(queue[i]);
            System.out.println("--------");
        }
        System.out.println();
      }
}


