class Node {
  int data;
  Node next;

  Node(int data)
  {
    this.data = data;
    this.next = null;
  }
}
// class Linked{
//     Node head;

//     //insert at the end
//     void insertAtEnd(int val)
//     {
//         Node node = new Node(val);
//         if(head == null)
//         {
//             head = node;
//             return ;
//         }
        
//         Node temp = head;
//         while(temp.next != null)
//         {
//             temp = temp.next;
//         }
//         temp.next = node;
//     }

//     //display
//     void display()
//     {
//         Node temp = head;
//         while(temp != null)
//         {
//             System.out.println(temp.data + "-->");
//             temp = temp.next;
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) 
//     {
//         //creating new node
//         Node first = new Node(5);
//         Node second = new Node(10);
//         Node third = new Node(10);
//         Node fourth = new Node(10);

//         //connecting nodes
//         first.next = second;
//         second.next = third;
//         third.next = fourth;

//         //creating the head refernce pointing to the first node
//         Linked newList = new Linked();
//         newList.head = first;
//         newList.insertAtEnd(35);

//         //displaying the list
//         newList.display();


//     }
// }


