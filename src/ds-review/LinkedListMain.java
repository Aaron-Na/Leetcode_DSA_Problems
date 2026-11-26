

public class LinkedListMain {
    public static void main(String[] args) {
       linkedlist list = new linkedlist();

       list.insertFirst(3);
       list.insertFirst(4);
       list.insertFirst(5);
       list.insertFirst(6);
       list.insertFirst(39);
       list.insertFirst(55);
       list.display();
       list.insertLast(66);
       list.display();
       list.insert(300, 2);
       list.display();
       list.deleteFirst();
       System.out.println(list.deleteFirst());
       list.display();
       list.deleteLast();
       list.display();
       list.delete(3);
       list.display();
    }
}
