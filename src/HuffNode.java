public class HuffNode {
    char symbol;
    int freq;
    int order;
    HuffNode left;
    HuffNode right;

    HuffNode(char symbol, int freq, int order){
        this.symbol = symbol;
        this.freq = freq;
        this.order = order;

    }
    
    boolean isLeaf(){
        return left == null && right == null;
    }
}
