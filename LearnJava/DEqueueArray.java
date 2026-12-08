public class DEqueueArray {
  //DEqueue using array
  // Step 1: declare the varibales
  int front;
  int rear;
  int size;
  int[] deque;//many things

  //step  2: construcotr
  public DEqueueArray(int size)
  {
    this.size = size;
    this.front = -1;
    this.rear = -1;
    this.deque = new int[size];

    //initiallty queue is empty
    front = -1;
    rear = -1;

  }

  //insert from front
  public void insertFront(int value)
  {
    //step1 : cheack overflow
    if((front == 0 && rear == size - 1)|| front == rear + 1)
    {
      System.out.println("DEqueue is overflow");
      return;
    }

    //step2: empty deqque
    if(front == -1)
    {
      front = rear = 0;

    }
    //step 3 : circular movement
    else if(front == 0)
    {
      front = size - 1;
    }

    //step 4 : move front backward
    else
    {
      front--;
    }

    //step 5 : insert value
    deque[front] = value;

  }

  //insert from rear
  public void insertRear(int value)
  {
    //step1 : cheack overflow
    if((front == 0 && rear == size - 1) || front == rear + 1)
    {
      System.out.println("dequeue is overflow");
      return;
    }
    //step2: empty deque
    if(front == -1)
    {
      front = rear = 0;
    }
    //step3: circular movement
    else if(rear == size - 1)
    {
      rear = 0;
    }
    //step4: move rear forward
    else
    {
      rear++;
    }
    //step5: insert value
    deque[rear] = value;
  }

  //delete from front
  public int deleteFront()
  {
    //step1: check underflow
    if(front == -1)
    {
      System.out.println("dequeue is underflow");
      return - 1;
    }
    //step 2 : store deleted value
    int value  = deque[front];

    //step 3 : check if only one element is present
    if(front == rear)
    {
      front = rear = -1;
    }
    //step 4 : circular movement
    else if(front == size - 1)
    {
      front = 0;
    }

    // step5 : move front forwward
    else
    {
      front++;
    }
    return value;
  }

  //delete from rear
  public int deleteRear()
  {
    //step1: check underflow
    if(rear == -1)
    {
      System.out.println("dequeue is underflow");
      return -1;
    }
    //step 2 : store deleted value
    int value = deque[rear];

    //step 3 : check if only one element is present
    if(front == rear)
    {
      front = rear = -1;
    }
    //step 4 : circular movement
    else if(rear == 0)
    {
      rear = size - 1;
    }
    //step 5 : move rear backward
    else
    {
      rear--;
    }
    return value;
  }

  //display
  public void display()
  {
    if(front == -1)
    {
      System.out.println("dequeue is empty");
      return;
    }
    System.out.println("dequeue: ");

    int i  = front;
    while(true)
    {
      System.out.println(deque[i] + " ");
      if( i ==rear)
      {
        break;
      }
      i = (i + 1) % size;

    }
    System.out.println();
  }
}
