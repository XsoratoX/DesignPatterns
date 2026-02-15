package templatemethod.simplebarista;

public abstract class CaffeinBeverage {
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        addCondiments();
    }

    protected abstract void brew();

    protected abstract void addCondiments();

    protected void boilWater() {
        System.out.println("お湯を沸かす");
    }

    protected void pourInCup() {
        System.out.println("カップに注ぐ");
    }
}
