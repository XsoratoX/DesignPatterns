package state.gumballstatewinner;

public class NoQuarterState implements State {
    private GumballMachine gumballMachine;

    public NoQuarterState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        this.gumballMachine.setState(this.gumballMachine.getHasQuarterState());
        System.out.println("25セントを投入しました");
    }

    public void ejectQuarter() {
        System.out.println("25セントを投入していません");
    }

    public void turnCrank() {
        System.out.println("ハンドルを回しましが，25セントを投入していません");
    }

    public void dispense() {
        System.out.println("まずお金を払う必要があります");
    }

    public void refill() {
    }

    public String toString() {
        return "25セントが投入されるのを待っています";
    }
}
