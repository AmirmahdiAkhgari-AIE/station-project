public class Stack {
    private final LinkedList list;
    private final int maxCount;
    private final long maxWeight;
    private long currentWeight;
    
    public Stack(int maxCount, long maxWeight) {
        this.list = new LinkedList();
        this.maxCount = maxCount;
        this.maxWeight = maxWeight;
        this.currentWeight = 0;
    }

    public PushResault checkPush(WagonNode node) {
        if (list.size() + 1 > maxCount) return PushResault.COUNT_FULL;
        if (currentWeight + node.weight > maxWeight) return PushResault.WEIGHT_EXCEEDED;
        return PushResault.OK;

    }

    public PushResault push(WagonNode node){
        PushResault r = checkPush(node);
        if(r != PushResault.OK) return r;
        list.addFirst(node);
        currentWeight += node.weight;
        return PushResault.OK;
      
    }

    public WagonNode pop() {
        WagonNode node = list.removeFirst();
        if (node != null) {
            currentWeight -= node.weight;
        }
        return node;
    }
    public  WagonNode peek(){
        return list.getFirst(); 
    }

    public boolean isEmpty(){
        return list.isEmpty();
    }

    public int size(){
        return list.size();
    }

    public long getCurrentWeight(){
        return currentWeight;
    }
    public int getMaxCount(){
        return maxCount;
    }

    public long getMaxWeight(){
        return maxWeight;
    }
    public int remainingCount(){
        return maxCount - list.size();
    }
    public long remainingWeight(){
        return maxWeight - currentWeight;
    }

    public WagonNode getHead(){
        return list.getHead();
    }

    public int clear(){
        currentWeight = 0;
        return list.clear();
    }


    
}
