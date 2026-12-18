public class LinkedList {
    private WagonNode head;
    private WagonNode tail;
    private int size;

    public LinkedList(){
        head = null;
        tail = null; 
        size = 0;
    }

    public void addFirst(WagonNode node){
        node.next = head;
        head = node;
        if (tail == null){
            tail =node;
        }
        size++;

    }

    public void addLast(WagonNode node){
        node.next = null;
        if (tail== null) {
            head = node;
            tail = node;
        }
        else {
            tail.next = node;
            tail = node;
        }
        size++;

    }

     public WagonNode removeFirst() {
        if (head == null) return null;
        WagonNode removed = head;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        removed.next = null;   
        size--;
        return removed;
    }

     public WagonNode getFirst() {
        return head;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
    public WagonNode getHead(){
        return head;
    }

    public int clear(){
        int n= 0;
        WagonNode cur = head;
        while (cur != null) {
            WagonNode nx = cur.next;
            cur.next = null;
            cur = nx;
            n++;

        }
        head = null ;
        tail = null;
        size = 0;
        return n;
    }

}

