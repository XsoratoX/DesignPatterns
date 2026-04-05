package state.gumballstate;

public class HasQuarterState implements State {
    private GumballMachine gumballMachine;

    public HasQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        System.out.println("もう一度25セントを投入することはできません");
    }

    public void ejectQuarter() {
        System.out.println("25セントを返却しました");
        this.gumballMachine.setState(this.gumballMachine.getNoQuarterState());
    }

    public void turnCrank() {
        System.out.println("ハンドルを回しました");
        this.gumballMachine.setState(this.gumballMachine.getSoldState());
    }

    public void dispense() {
        System.out.println("ハンドルを回す必要があります");
    }

    public void refill() {
    }

    public String toString() {
        return "ハンドルが回されるのを待っています";
    }
}
