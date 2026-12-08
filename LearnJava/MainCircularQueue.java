public class MainCircularQueue 
{
  public static void main(String[] args)
  {
    Circularqueue queue = new Circularqueue(7);
    queue.enqueue(10);
    queue.enqueue(20);
    queue.enqueue(30);
    queue.enqueue(40);
    queue.enqueue(50);
    queue.enqueue(60);
    queue.display();
    System.out.println("dequeue element is:" + queue.dequeue());
    System.out.println("dequeue element is:" + queue.dequeue());
    System.out.println("dequeue element is:" + queue.dequeue());

    queue.display();
    queue.enqueue(70);
    queue.display();
  }
}
