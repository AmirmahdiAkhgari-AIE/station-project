public class EventLog {
    private final StringBuilder log = new StringBuilder();

    public void record(char symbol){
        log.append(symbol);
    }
    
    public int lenght() {
        return log.length();
    }


    public String getLog(){
        return log.toString();
    }
}
