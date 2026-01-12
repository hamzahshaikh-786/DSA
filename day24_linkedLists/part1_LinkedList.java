// package day24_linkedLists;

// import java.util.LinkedList;  //not needed we built our own link list

public class part1_LinkedList {

    // linked lists craetion
    public static class Node {
        int data;
        Node next;

        // constuctor
        public Node(int data) {
            this.data = data; // Initializing !
            this.next = null;
        }
    }

    // lec 2 : ---------------------------------
    public static Node head; // not a node itself, its a refernce !
    public static Node tail;
    public static int size; // lec 7 : automaticaly initailized to 0 !!

    // lec 3 : ---------------------------------
    // didnt use static since we are calling it through ll made !! not directly
    // through main (note : static main can be called by static only!)
    // Q: Can LinkedList methods be static?
    // A: Yes, but then the list becomes shared and non-instantiable.
    public void addFirst(int data) { // --> O(1)
        // stp1 : create new node :
        Node newNode = new Node(data);
        size++;

        if (head == null) { // if list is empty
            head = tail = newNode;
            return;
        }

        // stp 2 : link 'next' to head
        newNode.next = head;

        // stp 3 : mae tis elemnt head !!
        head = newNode;

    }

    // lec 4 : addLast ------------------------
    public void addLast(int data) { // --> O(1)
        Node newNode = new Node(data);
        size++; // lec7
        if (head == null) {
            newNode = head = tail;
            return;
        }
        tail.next = newNode;
        tail = newNode;
    }

    // Lec 5 : Traversing a LL --> O(n) --------------------------------
    public void print() {
        if (head == null) { // BaseCase - optional; same as tail=null
            System.out.println("LL is empty");
            return;
        }
        Node temp = head; // !! -> 'Node' type !! ; just copies the ref!
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // note :You won’t get two independent linked lists — both ll1 and ll2 will
    // modify the same shared list (because head and tail are static).

    // lec 6 : add in middle -> O(n) ----------------------
    public void addMiddle(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head; // for traversing!!
        int i = 0;

        // finding right place just before idx to insert!
        while (i < idx - 1) {
            temp = temp.next; // goes to next nodes ref !!
            i++;
        }

        // Main Steps :
        newNode.next = temp.next;
        temp.next = newNode;
        // temp.next = newNode; //temp.next lostt !!! whcih is needed ahead
        // newNode.next = temp.next;
        // G.Collector will automatically dlete it if u dont link properly !
    }

    // lec 8 : remove first --> O(1)----------
    public int removeFirst() {
        // ll is empty
        if (size == 0) {
            System.out.println("ll is empty");
            return Integer.MIN_VALUE; // since we used "int" return type!
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // lec 9 : remove Last O(n) ----------------------------
    public int removeLast() {
        if (head == null) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        // we want prev at = size -2
        Node prev = head;
        int i = 0;
        while (i < size - 2) { // prev is one step ahead of i (i.e. at size-2)
            prev = prev.next;
            i++;
        }

        int val = prev.data;
        // main steps (below 2 line!)
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    // lec 10 : search in LL --> O(n) ----------------------------
    public int itrSearchLL(int key) {
        if (size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }
        Node temp = head;
        int i = 0;
        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    // lec 11 : Recursive search in LL --> TC/SC :O(n) -----------------
    public int recurSearchLL(Node tempHead, int key) {
        // bc :
        if (tempHead == null) {
            return -1;
        }

        // kaam (if found at current node) :
        // int i=0; // wont work since i resets very loop !!!
        if (tempHead.data == key) {
            return 0;
        }

        // recursive call :
        int idx = recurSearchLL(tempHead.next, key);

        // if not found in rest of list
        if (idx == -1) {
            return -1;
        }

        // else add 1 for current node
        return idx = idx + 1;

        // return -1; // even if u get result u discard it this way!!
    }

    // lec 12 : reverse LL --> O(n) -----------------------------
    public void reverseLL() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    // lec 13 : find and remove nth node from end --> O(n) ----------------
    public void deleteNthFromEnd(int n) {
        // calculate size
        Node temp = head;
        int sz = 0;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n > sz || n <= 0) {
            System.out.println("Invalid n");
            return;
        }

        if (sz == n) {
            head = head.next; // remove first logic !!
            return;
        }

        Node prev = head;
        int iToFind = sz - n;
        int i = 1;
        while (i < iToFind) {
            prev = prev.next;
        }

        prev.next = prev.next.next;

    }

    public static void main(String[] args) {
        part1_LinkedList ll = new part1_LinkedList(); // O(1)
        ll.print(); // if 'print' was static then no need of 'll.'print

        // add methods -----------------------------
        ll.addFirst(2);
        // ll.print();
        ll.addFirst(1);
        // ll.print();

        ll.addLast(3);
        // ll.print();
        ll.addLast(4);
        // ll.print();

        ll.addMiddle(2, 9);
        // ll.print();

        // System.out.println(ll.size); //5
        System.out.println("Size : " + size); // 5, this mthd prefrd since static variable

        // remove methods -----------------------------
        ll.print();
        ll.removeFirst();
        ll.print();

        ll.removeLast();
        ll.print();

        System.out.println("Size : " + size);

        // search methods ----------------------------------
        System.out.println("Item found at idx: " + ll.itrSearchLL(9));

        System.out.println("Item found at idx (rec): " + ll.recurSearchLL(head, 9));

        // reverse-----------------------
        System.out.print("reversed ll : ");
        ll.reverseLL();
        ll.print();

        System.out.print("deleteNthFromEnd : ");
        ll.deleteNthFromEnd(2);
        ll.print();
    }

}
