public class Main {
    public static void main(String[] args) {
       Station s = new Station(2, 100);

       System.out.println(s.enq(1,60).message);
       System.out.println(s.enq(2,40).message);
       System.out.println(s.enq(3,150).message);
       System.out.println(s.enq(1,10).message);

       System.out.println(s.push().message);
       System.out.println(s.push().message);
       System.out.println(s.push().message);
       System.out.println(s.bypass().message);
       System.out.println(s.pop().message);
       System.out.println(s.find(1).message);
       System.out.println(s.find(3).message);
       System.out.println(s.deq().message);
       System.out.println(s.enq(3, 5).message);


       System.out.println(s.getEventLog().getLog());



    }
}

