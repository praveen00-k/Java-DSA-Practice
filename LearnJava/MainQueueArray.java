public class MainQueueArray
{
    public static void main(String[] args)
    {
        //object
        QueueArray que = new QueueArray(6);

        //enqueue call
        que.enqueue(10);
        que.enqueue(20);
        que.enqueue(30);
        que.enqueue(40);
        que.enqueue(50);
        que.enqueue(60);

        System.out.println();
        //isempty
        System.out.println(que.isEmpty());

        //isfull
        System.out.println(que.isFull());
        System.out.println();

        //display call
        que.display();
        System.out.println();

        //first 
        System.out.println("first: " + que.first());

        //last
        System.out.println("last: " + que.last());
        System.out.println();

        //dequeue call
        que.dequeue();
        System.out.println();

        //display()
        que.display();

        //first 
        System.out.println("first: " + que.first());

        //last
        System.out.println("last: " + que.last());
        System.out.println();
        
    }
}
