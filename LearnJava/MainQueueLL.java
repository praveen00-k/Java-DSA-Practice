public class MainQueueLL {
  
  //queue using the linkedlist

  public static void main(String[] args) {
    QueueUsingLL queue = new QueueUsingLL();
    System.out.println("--------");
    System.out.println("initially");
    System.out.println("--------");

    queue.display();
    System.out.println();
    System.out.println("isEmpty: " + queue.isEmpty());

    System.out.println("--------");
    System.out.println("enqueue");
    System.out.println("--------");

    queue.enqueue(10);
    queue.enqueue(20);
    queue.enqueue(30);
    queue.enqueue(40);
    queue.enqueue(50);
    queue.enqueue(60);
    System.out.println();

    queue.display();
    System.out.println("front element : " + queue.peek());
    System.out.println();

    System.out.println("--------");
    System.out.println("dequeue");
    System.out.println("--------");

    System.out.println("remove one element: " + queue.dequeue());

        System.out.println();

        queue.display();
        System.out.println();

        System.out.println("-----------\n");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

        System.out.println();
        queue.display();

        System.out.println();

        System.out.println("is queue empty? " + queue.isEmpty());
        System.out.println();

        System.out.println("Try one more dequeue");

        
        System.out.println(queue.dequeue());
        System.out.println();
        
        System.out.println("try peek");
        System.out.println(queue.peek());mj
  }
}
