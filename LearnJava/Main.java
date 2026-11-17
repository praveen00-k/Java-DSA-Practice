public class Main {
    public static void main(String[] args) {
        LL list = new LL();

        list.insertFirst(2);
        list.insertFirst(32);
        list.insertFirst(28);
        list.insertFirst(12);
        list.insertAtLast(12);
        list.insertAtLast(55);
        list.insertAtIndex(100,2);
        list.display();
    }
}
