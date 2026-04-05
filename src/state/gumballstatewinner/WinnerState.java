package state.gumballstatewinner;

public class WinnerState implements State {
    private GumballMachine gumballMachine;

    public WinnerState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        System.out.println("お待ちください，ガムボールを既に渡している途中です");
    }

    public void ejectQuarter() {
        System.out.println("お待ちください，ガムボールを既に渡している途中です");
    }

    public void turnCrank() {
        System.out.println("再度回してもあなたにもう一つのガムボールを渡しません");
    }

    public void dispense() {
        this.gumballMachine.releaseBall();
        if (this.gumballMachine.getCount() == 0) {
            this.gumballMachine.setState(this.gumballMachine.getSoldOutState());
        } else {
            this.gumballMachine.releaseBall();
            System.out.println("勝利しました！25セントでガムボールを2つ手に入れれます");
            if (this.gumballMachine.getCount() > 0) {
                this.gumballMachine.setState(this.gumballMachine.getNoQuarterState());
            } else {
                System.out.println("おっと，ガムボールがなくなりました！");
                this.gumballMachine.setState(this.gumballMachine.getSoldOutState());
            }
        }
    }

    public void refill() {
    }

    public String toString() {
        return "勝利したので，25セントで2つのガムボールを出します";
    }
}
