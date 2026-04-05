package state.gumballstatewinner;

import java.util.Random;

public class HasQuarterState implements State {
    Random randomWinner = new Random(System.currentTimeMillis());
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
        int winner = randomWinner.nextInt(10);
        if ((winner == 0) && (this.gumballMachine.getCount() > 1)) {
            this.gumballMachine.setState(this.gumballMachine.getWinnerState());
        } else {
            this.gumballMachine.setState(this.gumballMachine.getSoldState());
        }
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
