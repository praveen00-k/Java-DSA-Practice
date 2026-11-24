public class Stack {
  int top = -1;
  int size;
  int values[];

  Stack(int size)
  {
    this.size = size;//current size
    top = -1;
    values = new int[size];//array created 
  }

  //isempty()
  boolean isEmpty()
  {
    return top == -1;
  }

  //isFull()
  boolean isFull()
  {
    return top == size-1;
  }

  //push()
  void push(int value)
  {
    if(isFull())
    {
      System.out.println("stack overflow");
      return ;
    }
    top++;
    values[top] = value;

    System.out.println();
    
  }
  //pop()
  int pop()
  {
    if(isEmpty())
    {
      System.out.println("Stack is khaali");
      return -1;
    }
    int value = values[top];
    top--;
    return value;
  }

  //stackTop()
  int stackTop()
  {
    if(isEmpty())
    {
      System.out.println("stack is empty");
      return -1;
    }
    return values[top];
  }

  //peek()
  int peek(int position)
  {
    int index = top - position -1;
    if(index < 0 || index > top)
    {
      System.out.println("invalid position");
      return -1;
    }
    return values[index];
  }

  //display()
  void display()
  {
    if(isEmpty())
    {
      System.out.println("stack is empty");
      return ;
    }
    System.out.println("\nstack elements");
    for(int  i = top; i >=0; i--)
    {
      System.out.println(values[i]);
    }
  }
}
