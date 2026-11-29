class Linked{
    Node head;
    Node tail;

    //insert at the end
    void insertAtEnd(int val)
    {
        Node node = new Node(val);
        if(head == null)
        {
            head = node;
            return ;
        }
        
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = node;
    }

    //insert at the first
    void insertFirst(int val)
    {
        Node node = new Node(val);
        node.next = head;
        head = node;
    }

    //insert at the specific index
    int size()
    {
        int count = 0;
        Node temp = head;

        while(temp != null)
        {
            count++;
            temp = temp.next;
        }
        return count;
    }
    void insertIndex(int val, int index)
    {
        if( index < 0 || index > size())
        {
            System.out.println("invalid index");
            return ;
        }

        if(index == 0)
        {
            insertFirst(val);
            return ;
        }

        if(index == size())
        {
            insertAtEnd(val);
            return ;
        }
        
        Node node = new Node(val);
        Node temp = head;
        for(int i = 0; i < index-1; i++)
        {
            temp = temp.next;
        }
        node.next = temp.next;
        temp.next = node;
    }

    //insert at the specific node
    void insertAtSpecific(int target, int val)
    {
        Node temp = head;
        while(temp != null && temp.data != target)
        {
            temp = temp.next;
        }

        if(temp == null)
        {
            System.out.println("target not fount");
            return ;
        }

        Node node = new Node(val);
        node.next = temp.next;
        temp.next =node;
    }

    //deleteFirst()
    public void deleteFirst()
    {
        //when list is empty no node
        if(head == null)
        {
            System.out.println("list is empty");
            return ;
        }

        //when only one node
        if(head == tail)
        {
            head = null;
            tail = null;
            return ;
        }
        head = head.next;
    }

    //delete the last node
    public void deleteLast()
    {
        if(head == null)
        {
            System.out.println("list is empty");
            return ;
        }

        if(head.next == null)
        {
            head = null;
            tail = null;
            return ;
        }

        Node temp = head;
        while(temp.next.next != null)
        {
            temp = temp.next;
        }

        temp.next = null;
        tail = temp;
    }

    //delete at specific index
    public void deleteAtIndex(int index)
    {
        if(index < 0 || index >= size())
        {
            System.out.println("invalid index");
            return ;
        }

        if(index == 0)
        {
            deleteFirst();
            return ;
        }

        Node temp = head;

        for(int i = 0; i < index-1; i++)
        {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        if(temp.next == null)
        {
            tail = temp;
        }
    }

    //delete a node by value;
    public void deleteByvalue(int val)
    {
        if(head == null)
        {
            System.out.println("list is empty");
            return ;
        }

        if(head.data == val)
        {
            deleteFirst();
            return ;
        }

        Node temp = head;
        while(temp.next != null && temp.next.data != val)
        {
            temp = temp.next;
        }

        if(temp.next == null)
        {
            System.out.println("value not found");
            return ;
        }

        temp.next = temp.next.next;
        if(temp.next == null)
        {
            tail = temp;
        }
    }


    //display
    void display()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println();
    }

    
    public static void main(String[] args) 
    {
        //creating new node
        Node first = new Node(5);
        Node second = new Node(10);
        Node third = new Node(15);
        Node fourth = new Node(13);

        //connecting nodes
        first.next = second;
        second.next = third;
        third.next = fourth;

        //creating the head refernce pointing to the first node
        Linked newList = new Linked();
        newList.head = first;
        newList.insertAtEnd(35);
        newList.insertFirst(55);
        newList.insertIndex(45,2);
        newList.display();
        newList.insertAtSpecific(15,50);

        //displaying the list
        newList.display();


    }
}
