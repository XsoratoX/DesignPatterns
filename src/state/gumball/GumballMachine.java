package state.gumball;

public class GumballMachine {
    private final static int SOLD_OUT = 0;
    private final static int NO_QUARTER = 1;
    private final static int HAS_QUARTER = 2;
    private final static int SOLD = 3;

    private int state = SOLD_OUT;
    private int count = 0; // this variable is amount of gumballs in this machine.

    public GumballMachine(int count) {
        this.count = count;
        if (this.count > 0) {
            this.state = NO_QUARTER;
        }
    }

    public void insertQuater() {
        if (this.state == HAS_QUARTER) {
            System.out.println("もう一度25セントを投入することはできません");
        } else if (this.state == NO_QUARTER) {
            this.state = HAS_QUARTER;
            System.out.println("25セントを投入しました");
        } else if (this.state == SOLD_OUT) {
            System.out.println("25セントを投入することはできません．売り切れです");
        } else if (this.state == SOLD) {
            System.out.println("お待ちください．ガムボールを出す準備をしています");
        }
    }

    public void ejectQuater() {
        if (this.state == HAS_QUARTER) {
            System.out.println("25セントを返却しました");
            this.state = NO_QUARTER;
        } else if (this.state == NO_QUARTER) {
            System.out.println("25セントを投入していません");
        } else if (this.state == SOLD) {
            System.out.println("申し訳ありません．すでにハンドルを回しています");
        } else if (this.state == SOLD_OUT) {
            System.out.println("返金できません．まだ25セントを投入していません");
        }
    }

    public void turnCrank() {
        if (this.state == SOLD) {
            System.out.println("2回回してもガムボールをもう1つ手に入れることはできません");
        } else if (this.state == NO_QUARTER) {
            System.out.println("ハンドルを回しましが，25セントを投入していません");
        } else if (this.state == SOLD_OUT) {
            System.out.println("ハンドルを回しましたが，ガムボールがありません");
        } else if (this.state == HAS_QUARTER) {
            System.out.println("ハンドルを回しました");
            this.state = SOLD;
            dispense();
        }
    }

    public void dispense() {
        if (this.state == SOLD) {
            System.out.println("ガムボールがスロットから出てきます");
            this.count--;
            if (this.count == 0) {
                System.out.println("おっと，ガムボールがなくなりました！");
                this.state = SOLD_OUT;
            } else {
                this.state = NO_QUARTER;
            }
        } else if (this.state == NO_QUARTER) {
            System.out.println("まずお金を払う必要があります");
        } else if (this.state == SOLD_OUT) {
            System.out.println("販売するガムボールはありません");
        } else if (this.state == HAS_QUARTER) {
            System.out.println("ハンドルを回す必要があります");
        }
    }

    public void refill(int numGumballs) {
        this.count = numGumballs;
        this.state = NO_QUARTER;
    }

    public String toString() {
        StringBuffer result = new StringBuffer();
        result.append("\nMighty Gumball, Inc.");
        result.append("\nJava対応据付型ガムボール #2004\n");
        result.append("在庫：" + this.count + " 個のガムボール");
        result.append("\nマシンは");
        if (state == SOLD_OUT) {
            result.append("売り切れです");
        } else if (state == NO_QUARTER) {
            result.append("25セントが投入されるのを待っています");
        } else if (state == HAS_QUARTER) {
            result.append("ハンドルが回されるのを待っています");
        } else if (state == SOLD) {
            result.append("ガムボールを運んでいます");
        }
        result.append("\n");
        return result.toString();
    }
}
