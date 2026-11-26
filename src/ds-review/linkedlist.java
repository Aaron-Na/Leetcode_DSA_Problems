public class linkedlist {

    private Node head;
    private Node tail;

    private int size;

    public linkedlist(){
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){
        tail = head;
        }
       
        size += 1;
    }

    public void insertLast(int val){
        if(tail == null){ //list is empty
            insertFirst(val); //insert first
            return;
        }
        
        Node node = new Node(val); //create new node

        tail.next = node; //current tail points to new node
        tail = node; //tail becomes new node
        size++; //increment

    }


    public void display(){
        Node temp = head;
        while(temp != null){
        System.out.print(temp.value + "->");
        temp = temp.next;
        }
        System.out.println("End!");
    }

    private class Node{ 
        private int value;
        private Node next;
        
    public Node(int value){
        this.value = value;
    }
    public Node(int value, Node next){
        this.value = value;
        this.next = next;
    }
 }

    
}
