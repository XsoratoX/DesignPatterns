package templatemethod.simplebarista;

public class Tea extends CaffeinBeverage {
    protected void brew() {
        System.out.println("紅茶を浸す");
    }

    protected void addCondiments() {
        System.out.println("レモンを追加する");
    }
}
