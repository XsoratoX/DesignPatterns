package proxy.gumball;

public class GumballMonitor {
    private GumballMachine machine;

    public GumballMonitor(GumballMachine gumballMachine) {
        this.machine = machine;
    }

    public void report() {
        System.out.println("ガムボールマシン：" + machine.getLocation());
        System.out.println("現在の在庫：" + machine.getCount() + "個のガムボール");
        System.out.println("現在の状態：" + machine.getState());
    }
}
