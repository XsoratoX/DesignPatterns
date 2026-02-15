package templatemethod.simplebarista;

public class Coffee extends CaffeinBeverage {
    protected void brew() {
        System.out.println("フィルタでコーヒーをドリップする");
    }

    protected void addCondiments() {
        System.out.println("砂糖とミルクを追加する");
    }
}