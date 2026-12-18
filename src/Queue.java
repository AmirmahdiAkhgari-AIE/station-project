public class Queue {
    private final LinkedList list;

    public Queue(){
        this.list = new LinkedList();
    }

    public void enqueue(WagonNode node){
        list.addLast(node);
    }

    public WagonNode dequeue(){
        return list.removeFirst();
    }

    public WagonNode peak(){
        return list.getFirst();
    }

    public boolean isEmpty(){
        return list.isEmpty();
    }
    public int size(){
        return list.size();
    }

    public WagonNode getHead(){
        return list.getHead();
    }

    public int clear(){
        return list.clear();
    }
}
