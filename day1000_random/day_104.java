public class day_104 {

    // node class
    public static class Node {
        int data;
        Node next;

        public Node (int data){
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int   size;

    public void addFirst(int data){
        // step 1 :
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        
        // step 2 : 
        newNode.next = head;
        
        // step 3 :
        head = newNode;
    }
    
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        
        tail.next = newNode;
        
        tail = newNode;
    }
    
    public void printLinkedList() {
        if (head == null) {
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
    public void addMiddle(int idx, int data){
        if (head == null) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;

        Node temp = head;
        int i =0;

        while (i < idx-1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public int removeFirst(){
        if (size == 0) {
            System.out.println("LL is empty!");
            return Integer.MIN_VALUE;  //since we used int return type!!
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head .next;
        size --;
        return val;
    }

    public static void main(String[] args){
        day_104 ll = new day_104();

        ll.printLinkedList();

        ll.addFirst(2);
        ll.printLinkedList();
        ll.addFirst(1);
        ll.printLinkedList();
        
        ll.addLast(3);
        ll.printLinkedList();
        ll.addLast(4);
        ll.printLinkedList();
        
        ll.addMiddle(2, 9);
        ll.printLinkedList();
        
        ll.removeFirst();
        ll.printLinkedList();


        System.out.println(ll.size);
    }
}
