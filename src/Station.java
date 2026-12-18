public class Station {
    private final Queue inputQueue = new Queue();
    private final Stack stack;
    private final Queue outputQueue = new Queue();
    private final IdRigistery usedIds = new IdRigistery();
    private final EventLog eventLog = new EventLog();

    public Station(int m, int W) {
        this.stack = new Stack(m, W);
    }

    private Result fail(String message) {
        eventLog.record('F');
        return new Result(false, message);
    }

    public Result enq(int id, int weight) {
        if (id <= 0)
            return fail("شناسه باید عددی صحیح و مثبت باشد");
        if (weight <= 0)
            return fail("وزن باید عددی صحیح و مثبت باشد");
        if (!usedIds.add(id))
            return fail("این شناسه تکراری میباشد");
        inputQueue.enqueue(new WagonNode(id, weight));
        eventLog.record('A');
        return new Result(true, "واگن + id + به صف ورودی اضافه شد");

    }

    public Result push() {
        WagonNode first = inputQueue.peak();
        if (first == null)
            return fail("هیچ صف ورودی ای نیست");
        PushResault r = stack.checkPush(first);
        if (r == PushResault.COUNT_FULL)
            return fail("کمبود ظرفیت!!");
        if (r == PushResault.WEIGHT_EXCEEDED)
            return fail("وزن بار بیشتر از حد مجاز");
        WagonNode node = inputQueue.dequeue();
        stack.push(node);
        eventLog.record('B');
        return new Result(true, "واگن " + node.id + "به استک اضافه شد");

    }

    public Result pop() {
        if (stack.isEmpty())
            return fail("استک خالی است");
        WagonNode node = stack.pop();
        outputQueue.enqueue(node);
        eventLog.record('C');
        return new Result(true, "واگن" + node.id + "از استک به صف خروجی رفت");

    }

    public Result bypass() {
        if (inputQueue.isEmpty())
            return fail("صف ورودی خالی است");
        WagonNode node = inputQueue.dequeue();
        outputQueue.enqueue(node);
        eventLog.record('D');
        return new Result(true, "واگن" + node.id + "مستقیم به صف خروجی رفت");

    }

    public Result deq() {
        if (outputQueue.isEmpty())
            return fail("صف خروجی خالی است");
        WagonNode node = outputQueue.dequeue();
        eventLog.record('E');
        return new Result(true, "واگن" + node.id + "از ایستگاه حرکت کرد");

    }

    public Result find(int id) {
        int posittion = 1;
        for (WagonNode n = inputQueue.getHead(); n != null; n = n.next, posittion++) {
            if (n.id == id)
                return new Result(true, "صف ورودی جایگاه" + posittion + "وزن" + n.weight);

        }

        posittion = 1;
        for (WagonNode n = stack.getHead(); n != null; n = n.next, posittion++) {
            if (n.id == id)
                return new Result(true, "استک جایگاه" + posittion + "وزن" + n.weight);
        }

        posittion = 1;
        for (WagonNode n = outputQueue.getHead(); n != null; n = n.next, posittion++) {
            if (n.id == id)
                return new Result(true, "صف خروجی جایگاه" + posittion + "وزن" + n.weight);

        }
        return new Result(false, "واگن" + id + "پیدا نشد");

    }

    public Queue getInputQueue() {
        return inputQueue;
    }

    public Stack getStack() {
        return stack;
    }

    public Queue getOutputQueue() {
        return outputQueue;
    }

    public EventLog getEventLog() {
        return eventLog;
    }

    public Result rejectCommand(String message) {
        return fail(message);
    }

    public int shutdown(){
        return inputQueue.clear() + stack.clear() + outputQueue.clear();
    }
}
