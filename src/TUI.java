import java.util.Scanner;


public class TUI {
    private static  final int MAX_LINE = 200;
    private final Station station;
    private  final Scanner in;
    private String lastMessage = "خوش آمدید";
    private boolean lastOk = true;

    public TUI (Station station, Scanner in){
    this.station= station;
    this.in =in;
    
    }

    public void run(){
        boolean running =true;
        while (running) {
            render();
            System.out.print(">");
            if (!in.hasNextLine()) 
                break;
            String line =in.nextLine().trim();
            if (line.isEmpty()) 
                continue;
            if (line. length() > MAX_LINE){
                Result r = station.rejectCommand("مقدار ورودی بیشتر از حد مجاز");
                lastOk = false;
                lastMessage = "خطا" + r.message;
                continue;

            }
            try{
                running = execute(line);

            }
            catch (RuntimeException e){
                Result r = station.rejectCommand("ورودی اشتباه")
                lastOk = false;
                lastMessage = "خطا" + r.message;

            }
            
        }
    }

    private boolean execute(String line){
        String[] t = Parser.tokenize(line);
        String cmd = t[0].toUpperCase();
        Result r;


        switch (cmd) {
            case "ENQ":{
                if (t.length !=3 ) {
                    r= bad("ENQ حداثل دو کرکتر نیاز دارد");
                    break;
                }
                int id = Parser.parsePositiveInt(t[1]);
                int w = Parser.parsePositiveInt(t[2]);
                if(id <0 || w <0){
                    r = bad("ENQ باید مقدار مثبت داشته باشد");
                    break;
                }
                r = station.enq(id, w);
                break;
            }
            case "Push" :
                r = noArgs(t , "Push") ? station.push() : bad("Push مقداری نمیگیرد");
                break;
            case "Pop" : 
                r = noArgs(t , "Pop") ? station.pop() : bad("Pop مقداری نمیگیرد"); 
                break;
            case "BYPASS" : 
                r = noArgs(t , "BYPASS") ? station.bypass() : bad("BYPASS مقداری نمیگیرد"); 
                break;
            case "DEQ" : 
                r = noArgs(t , "DEQ") ? station.deq() : bad("DEQ مقداری نمیگیرد"); 
                break;
            case "FIND" : {
                if(t.length != 2){
                    r = bad("find دقیقا یک مقدار میگیرد") ; 
                    break;
                }
                int id = Parser.parsePositiveInt(t[1]);
                if (id<0 ){ 
                    r = bad("Find باید مقادیر مثبت بگیرد"); 
                    break;
                }
                r= station.find(id);
                break;
            }
            case "SHOW" : 
                r = noArgs(t , "SHOW") ? new Result(true, "موقعیت استیشن رفرش شد") : bad("Show مقداری نمیگیرد"); 
                break;
            case "HELP" : 
                r = noArgs(t , "HELP") ? new Result(true, helpText()) : bad("Help مقداری نمیگیرد"); 
                break;
            case "COMPRESS" : 
                if(noArgs(t , "COMPRESS")){
                    Huffman.run(station.getEventLog().getLog(),null);
                    r = new Result(true, "هافمن پیاده سازی شده");
                }
                else{
                    r = bad("COMPRESS مثداری نمیگیرد");
                }
                break;

            case "EXIT" :
                if (noArgs(t , "EXIT")){
                    int freed = station.shutdown();
                    System.out.println(freed + "ترخیص شد");
                    return false;
                }
                r= bad("EXIT مقداری نمیگیرد");
                break;
            default :
                r = bad("برای راهنمایی help بنویسید");

        }
        lastMessage = (r.success ? "[OK] " : "[ERROR] ") + r.message;
        return true;
    }

        private boolean noArgs(String[] t , String cmd){
             return t.length == 1;
            }
        private Result bad(String msg){
            return station.rejectCommand(msg);

        }
        private String helpText(){
            return "ENQ <id> , <weight> | PUSH | POP |BYPASS | DEQ |FIND<id> |SHOW| COMPRESS| HELP |EXIT";
        }

        private void render(){
            System.out.println();   
            System.out.println("-------------------------------------------------------------------------");
            System.out.println("                            ایستگاه سپیدار                              ");
            System.out.println("-------------------------------------------------------------------------");
            printQueue("صف ورودی" , station.getInputQueue());
            printStack();
            printQueue("صف خروجی " , station.getOutputQueue());
            System.out.println("-------------------------------------------------------------------------");
            System.err.println("آخرین ها:"+ lastMessage);
            System.out.println("-------------------------------------------------------------------------");
        }

        private void printQueue(String title, Queue q){
            StringBuilder sb = new StringBuilder();
            for (WagonNode n = q.getHead(); n!= null; n= n.next){
                sb.append(n.id).append("  ,  ").append(n.weight);
            }
            System.out.println("[" + title + "size :" + q.size());
            System.out.println("[" + (q.isEmpty() ? "(empty)" : sb.toString()));
        }


        private void printStack(){
            Stack s = station.getStack();
            StringBuilder sb = new StringBuilder();
            for ( WagonNode n = s.getHead();n!= null; n= n.next){
                sb.append(n.id).append("  ,  ").append(n.weight);

            }
            System.out.println( "تعداد استک:" + s.size() + "/" +s.getMaxCount()  
            + "وزن:" + s.getCurrentWeight() + "/'" + s.getMaxWeight());
            System.out.println("[" + (s.isEmpty() ? "empty" : sb.toString()));
            System.out.println("مقدار باقی مانده" + s.remainingCount() 
        + "وزن:" + s.remainingWeight());

        }


    }



    

