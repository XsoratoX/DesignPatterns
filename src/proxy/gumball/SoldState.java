package proxy.gumball;

public class SoldState implements State {
    private static final long serialVersionUID = 2L;
    private transient GumballMachine gumballMachine;

    public SoldState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        System.out.println("お待ちください．ガムボールを出す準備をしています");
    }

    public void ejectQuarter() {
        System.out.println("申し訳ありません．すでにハンドルを回しています");
    }

    public void turnCrank() {
        System.out.println("2回回してもガムボールをもう1つ手に入れることはできません");
    }

    public void dispense() {
        this.gumballMachine.releaseBall();
        if (this.gumballMachine.getCount() > 0) {
            this.gumballMachine.setState(this.gumballMachine.getNoQuarterState());
        } else {
            System.out.println("おっと，ガムボールがなくなりました！");
            this.gumballMachine.setState(this.gumballMachine.getSoldOutState());
        }
    }

    public void refill() {
    }

    public String toString() {
        return "ガムボールを運んでいます";
    }
}
